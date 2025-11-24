package view;

import controller.Controller;
import model.Cliente;
import model.Computadores;
import model.Venda;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class PainelVendas extends JPanel {

    private JComboBox<Cliente> comboClientes;
    private JComboBox<Computadores> comboComputadores;
    private JTextField txtDataVenda;
    private JTextField txtValorTotal;
    private JTable tabelaVendas;
    private DefaultTableModel modeloTabela;
    private int linhaSelecionada = -1;

    private Controller controller;
    private CardLayout layout;
    private JPanel conteudo;

    public PainelVendas(Controller controller) {
        this.controller = controller;
        this.layout = new CardLayout();
        this.conteudo = new JPanel(layout);

        setLayout(new BorderLayout());
        setBackground(Color.LIGHT_GRAY);

        JLabel titulo = new JLabel("Gestão de Vendas", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 20));

        JButton btnEfectuar = new JButton("Efectuar Venda");
        JButton btnListar = new JButton("Listar Vendas");

        JPanel botoes = new JPanel(new FlowLayout());
        botoes.add(btnEfectuar);
        botoes.add(btnListar);

        conteudo.add(criarFormularioVenda(), "formulario");
        conteudo.add(criarPainelListagem(), "lista");

        btnEfectuar.addActionListener(e -> layout.show(conteudo, "formulario"));
        btnListar.addActionListener(e -> {
            atualizarTabela();
            layout.show(conteudo, "lista");
        });

        add(titulo, BorderLayout.NORTH);
        add(botoes, BorderLayout.CENTER);
        add(conteudo, BorderLayout.SOUTH);
    }

    private JPanel criarFormularioVenda() {
        JPanel painel = new JPanel(new GridLayout(6, 2, 10, 10));
        painel.setBorder(BorderFactory.createTitledBorder("Nova Venda"));

        comboClientes = new JComboBox<>();
        comboComputadores = new JComboBox<>();
        txtDataVenda = new JTextField();
        txtValorTotal = new JTextField();

        JButton btnSalvar = new JButton("Salvar");
        JButton btnLimpar = new JButton("Limpar");

        carregarClientesEComputadores();

        painel.add(new JLabel("Cliente:"));
        painel.add(comboClientes);
        painel.add(new JLabel("Computador:"));
        painel.add(comboComputadores);
        painel.add(new JLabel("Data da Venda:"));
        painel.add(txtDataVenda);
        painel.add(new JLabel("Valor Total:"));
        painel.add(txtValorTotal);
        painel.add(btnSalvar);
        painel.add(btnLimpar);

        btnSalvar.addActionListener(e -> salvarVenda());
        btnLimpar.addActionListener(e -> limparFormulario());

        return painel;
    }

    private JPanel criarPainelListagem() {
        JPanel painel = new JPanel(new BorderLayout());
        modeloTabela = new DefaultTableModel(new String[]{"Cliente", "Computador", "Data", "Valor"}, 0);
        tabelaVendas = new JTable(modeloTabela);

        JButton btnEditar = new JButton("Editar");
        JButton btnExcluir = new JButton("Excluir");

        JPanel acoes = new JPanel();
        acoes.add(btnEditar);
        acoes.add(btnExcluir);

        btnEditar.addActionListener(e -> carregarVendaSelecionada());
        btnExcluir.addActionListener(e -> excluirVenda());

        painel.add(new JScrollPane(tabelaVendas), BorderLayout.CENTER);
        painel.add(acoes, BorderLayout.SOUTH);

        return painel;
    }

    private void carregarClientesEComputadores() {
        comboClientes.removeAllItems();
        comboComputadores.removeAllItems();

        List<Cliente> clientes = controller.listarClientes();
        for (Cliente c : clientes) comboClientes.addItem(c);

        List<Computadores> computadores = controller.listarComputadores();
        for (Computadores c : computadores) comboComputadores.addItem(c);

        comboClientes.setSelectedIndex(-1);
        comboComputadores.setSelectedIndex(-1);
    }

    private void salvarVenda() {
        Cliente cliente = (Cliente) comboClientes.getSelectedItem();
        Computadores computador = (Computadores) comboComputadores.getSelectedItem();
        String dataVenda = txtDataVenda.getText();

        if (cliente == null || computador == null) {
            JOptionPane.showMessageDialog(this, "Selecione cliente e computador.", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        double valorTotal;
        try {
            valorTotal = Double.parseDouble(txtValorTotal.getText());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Valor inválido.", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Venda venda = new Venda(cliente, computador, dataVenda, valorTotal);

        if (linhaSelecionada >= 0) {
            controller.atualizarVenda(linhaSelecionada, venda);
            linhaSelecionada = -1;
        } else {
            controller.registrarVenda(venda);
        }

        limparFormulario();
        atualizarTabela();
        JOptionPane.showMessageDialog(this, "Venda salva com sucesso!");
    }

    private void excluirVenda() {
        linhaSelecionada = tabelaVendas.getSelectedRow();
        if (linhaSelecionada >= 0) {
            controller.eliminarVenda(linhaSelecionada);
            atualizarTabela();
            limparFormulario();
            linhaSelecionada = -1;
        } else {
            JOptionPane.showMessageDialog(this, "Selecione uma venda para excluir.");
        }
    }

    private void carregarVendaSelecionada() {
        linhaSelecionada = tabelaVendas.getSelectedRow();
        if (linhaSelecionada >= 0) {
            Venda venda = controller.listarVendas().get(linhaSelecionada);
            comboClientes.setSelectedItem(venda.getCliente());
            comboComputadores.setSelectedItem(venda.getComputador());
            txtDataVenda.setText(venda.getDataVenda());
            txtValorTotal.setText(String.valueOf(venda.getValorTotal()));
            layout.show(conteudo, "formulario");
        }
    }

    private void atualizarTabela() {
        modeloTabela.setRowCount(0);
        for (Venda v : controller.listarVendas()) {
            modeloTabela.addRow(new Object[]{
                    v.getCliente().getNome(),
                    v.getComputador().getModelo(),
                    v.getDataVenda(),
                    v.getValorTotal()
            });
        }
    }

    private void limparFormulario() {
        comboClientes.setSelectedIndex(-1);
        comboComputadores.setSelectedIndex(-1);
        txtDataVenda.setText("");
        txtValorTotal.setText("");
        tabelaVendas.clearSelection();
    }
}

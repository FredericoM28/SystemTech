package view;

import controller.Controller;
import model.Computadores;



//import controller.Controller;
//import model.Computadores;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class PainelComputadores extends JPanel {

    private Controller controller;

    private JTextField txtNumSerie, txtMarca, txtModelo, txtProcessador, txtMemoria, txtTamanhoDisco, txtPreco;
    private JCheckBox chkEstado;
    private JTable tabelaComputadores;
    private DefaultTableModel modeloTabela;
    private int linhaSelecionada = -1;

    public PainelComputadores(Controller controller) {
        this.controller = controller;
        setLayout(new BorderLayout(10, 10));

        JPanel painelFormulario = new JPanel(new GridLayout(9, 2, 5, 5));

        painelFormulario.add(new JLabel("Número de Série:"));
        txtNumSerie = new JTextField();
        painelFormulario.add(txtNumSerie);

        painelFormulario.add(new JLabel("Marca:"));
        txtMarca = new JTextField();
        painelFormulario.add(txtMarca);

        painelFormulario.add(new JLabel("Modelo:"));
        txtModelo = new JTextField();
        painelFormulario.add(txtModelo);

        painelFormulario.add(new JLabel("Processador:"));
        txtProcessador = new JTextField();
        painelFormulario.add(txtProcessador);

        painelFormulario.add(new JLabel("Memória:"));
        txtMemoria = new JTextField();
        painelFormulario.add(txtMemoria);

        painelFormulario.add(new JLabel("Tamanho do Disco:"));
        txtTamanhoDisco = new JTextField();
        painelFormulario.add(txtTamanhoDisco);

        painelFormulario.add(new JLabel("Preço:"));
        txtPreco = new JTextField();
        painelFormulario.add(txtPreco);

        painelFormulario.add(new JLabel("Estado (Ativo):"));
        chkEstado = new JCheckBox();
        painelFormulario.add(chkEstado);

        JButton btnSalvar = new JButton("Salvar");
        JButton btnExcluir = new JButton("Excluir");
        painelFormulario.add(btnSalvar);
        painelFormulario.add(btnExcluir);

        add(painelFormulario, BorderLayout.NORTH);

        modeloTabela = new DefaultTableModel(new String[]{
                "Nº Série", "Marca", "Modelo", "Processador", "Memória", "Tamanho Disco", "Preço", "Estado"
        }, 0);
        tabelaComputadores = new JTable(modeloTabela);
        JScrollPane scrollPane = new JScrollPane(tabelaComputadores);
        add(scrollPane, BorderLayout.CENTER);

        atualizarTabela();

        btnSalvar.addActionListener(e -> salvarComputador());
        btnExcluir.addActionListener(e -> excluirComputador());

        tabelaComputadores.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                carregarComputadorSelecionado();
            }
        });
    }

    private void salvarComputador() {
        int numSerie;
        double preco;

       try {
    String input = txtNumSerie.getText().trim();
    if (input.isEmpty()) throw new NumberFormatException();
    numSerie = Integer.parseInt(input);
} catch (NumberFormatException e) {
    JOptionPane.showMessageDialog(this, "Número de série inválido. Digite um número inteiro.", "Erro", JOptionPane.ERROR_MESSAGE);
    return;
}


        try {
            preco = Double.parseDouble(txtPreco.getText());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Preço inválido", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Computadores comp = new Computadores();
        comp.setNumSerie(numSerie);
        comp.setMarca(txtMarca.getText());
        comp.setModelo(txtModelo.getText());
        comp.setProcessador(txtProcessador.getText());
        comp.setMemoria(txtMemoria.getText());
        comp.setTamanhoDisco(txtTamanhoDisco.getText());
        comp.setPreco(preco);
        comp.setEstado(chkEstado.isSelected());

        if (linhaSelecionada >= 0) {
            controller.atualizarComputador(linhaSelecionada, comp);
            linhaSelecionada = -1;
        } else {
            controller.registrarComputador(comp);
        }

        limparFormulario();
        atualizarTabela();
    }

    private void excluirComputador() {
        if (linhaSelecionada >= 0) {
            controller.eliminarComputador(linhaSelecionada);
            limparFormulario();
            atualizarTabela();
            linhaSelecionada = -1;
        } else {
            JOptionPane.showMessageDialog(this, "Selecione um computador para excluir.");
        }
    }

    private void carregarComputadorSelecionado() {
        linhaSelecionada = tabelaComputadores.getSelectedRow();
        if (linhaSelecionada >= 0) {
            Computadores comp = controller.listarComputadores().get(linhaSelecionada);
            txtNumSerie.setText(String.valueOf(comp.getNumSerie()));
            txtMarca.setText(comp.getMarca());
            txtModelo.setText(comp.getModelo());
            txtProcessador.setText(comp.getProcessador());
            txtMemoria.setText(comp.getMemoria());
            txtTamanhoDisco.setText(comp.getTamanhoDisco());
            txtPreco.setText(String.valueOf(comp.getPreco()));
            chkEstado.setSelected(comp.isEstado());
        }
    }

    private void atualizarTabela() {
        modeloTabela.setRowCount(0);
        for (Computadores c : controller.listarComputadores()) {
            modeloTabela.addRow(new Object[]{
                    c.getNumSerie(),
                    c.getMarca(),
                    c.getModelo(),
                    c.getProcessador(),
                    c.getMemoria(),
                    c.getTamanhoDisco(),
                    c.getPreco(),
                    c.isEstado() ? "Ativo" : "Inativo"
            });
        }
    }

    private void limparFormulario() {
        txtNumSerie.setText("");
        txtMarca.setText("");
        txtModelo.setText("");
        txtProcessador.setText("");
        txtMemoria.setText("");
        txtTamanhoDisco.setText("");
        txtPreco.setText("");
        chkEstado.setSelected(false);
        tabelaComputadores.clearSelection();
    }
}

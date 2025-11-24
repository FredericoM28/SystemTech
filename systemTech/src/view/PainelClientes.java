package view;

import javax.swing.*;

import controller.Controller;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


import controller.Controller;
import model.Cliente;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class PainelClientes extends JPanel {

    private Controller controller;

    private JTextField txtNome, txtNumBi, txtBairro, txtNumTelefone;
    private JTable tabelaClientes;
    private DefaultTableModel modeloTabela;
    private int linhaSelecionada = -1;

    public PainelClientes(Controller controller) {
        this.controller = controller;
        setLayout(new BorderLayout(10, 10));

        // Formulario
        JPanel painelFormulario = new JPanel(new GridLayout(5, 2, 5, 5));

        painelFormulario.add(new JLabel("Nome:"));
        txtNome = new JTextField();
        painelFormulario.add(txtNome);

        painelFormulario.add(new JLabel("Nº BI:"));
        txtNumBi = new JTextField();
        painelFormulario.add(txtNumBi);

        painelFormulario.add(new JLabel("Bairro:"));
        txtBairro = new JTextField();
        painelFormulario.add(txtBairro);

        painelFormulario.add(new JLabel("Nº Telefone:"));
        txtNumTelefone = new JTextField();
        painelFormulario.add(txtNumTelefone);

        JButton btnSalvar = new JButton("Salvar");
        JButton btnExcluir = new JButton("Excluir");
        painelFormulario.add(btnSalvar);
        painelFormulario.add(btnExcluir);

        add(painelFormulario, BorderLayout.NORTH);

        // Tabela
        modeloTabela = new DefaultTableModel(new String[]{"Nome", "Nº BI", "Bairro", "Nº Telefone"}, 0);
        tabelaClientes = new JTable(modeloTabela);
        JScrollPane scrollPane = new JScrollPane(tabelaClientes);
        add(scrollPane, BorderLayout.CENTER);

        // Carregar dados iniciais
        atualizarTabela();

        // Eventos
        btnSalvar.addActionListener(e -> salvarCliente());
        btnExcluir.addActionListener(e -> excluirCliente());

        tabelaClientes.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                carregarClienteSelecionado();
            }
        });
    }

    private void salvarCliente() {
        String nome = txtNome.getText();
        String numBi = txtNumBi.getText();
        String bairro = txtBairro.getText();
        int numTelefone;

        try {
            numTelefone = Integer.parseInt(txtNumTelefone.getText());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Número de telefone inválido", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Cliente cliente = new Cliente();
        cliente.setNome(nome);
        cliente.setNumBi(numBi);
        cliente.setBairro(bairro);
        cliente.setNumTelefone(numTelefone);

        if (linhaSelecionada >= 0) {
            controller.atualizarCliente(linhaSelecionada, cliente);
            linhaSelecionada = -1;
        } else {
            controller.registrarCliente(cliente);
        }

        limparFormulario();
        atualizarTabela();
    }

    private void excluirCliente() {
        if (linhaSelecionada >= 0) {
            controller.eliminarCliente(linhaSelecionada);
            limparFormulario();
            atualizarTabela();
            linhaSelecionada = -1;
        } else {
            JOptionPane.showMessageDialog(this, "Selecione um cliente na tabela para excluir.");
        }
    }

    private void carregarClienteSelecionado() {
        linhaSelecionada = tabelaClientes.getSelectedRow();
        if (linhaSelecionada >= 0) {
            Cliente cliente = controller.listarClientes().get(linhaSelecionada);
            txtNome.setText(cliente.getNome());
            txtNumBi.setText(cliente.getNumBi());
            txtBairro.setText(cliente.getBairro());
            txtNumTelefone.setText(String.valueOf(cliente.getNumTelefone()));
        }
    }

    private void atualizarTabela() {
        modeloTabela.setRowCount(0);
        for (Cliente c : controller.listarClientes()) {
            modeloTabela.addRow(new Object[]{
                    c.getNome(),
                    c.getNumBi(),
                    c.getBairro(),
                    c.getNumTelefone()
            });
        }
    }

    private void limparFormulario() {
        txtNome.setText("");
        txtNumBi.setText("");
        txtBairro.setText("");
        txtNumTelefone.setText("");
        tabelaClientes.clearSelection();
    }
}

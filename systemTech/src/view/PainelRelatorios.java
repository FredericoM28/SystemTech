package view;

import controller.Controller;
import model.Cliente;
import model.Computadores;
import model.Venda;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.print.PrinterException;
import java.util.List;

public class PainelRelatorios extends JPanel {

    private Controller controller = new Controller();
    private JTextArea txtRelatorio;

    public PainelRelatorios() {
        setLayout(new BorderLayout());
        setBackground(new Color(245, 245, 245));

        // Para texto
        txtRelatorio = new JTextArea(20, 50);
        txtRelatorio.setEditable(false);
        txtRelatorio.setFont(new Font("Monospaced", Font.PLAIN, 13));
        txtRelatorio.setMargin(new Insets(10, 10, 10, 10));

        JScrollPane scroll = new JScrollPane(txtRelatorio);
        add(scroll, BorderLayout.CENTER);

        // botoes
        JButton btnGerarRelatorio = new JButton("Gerar Relatório");
        JButton btnImprimir = new JButton("Imprimir");

        estilizarBotao(btnGerarRelatorio);
        estilizarBotao(btnImprimir);

        btnGerarRelatorio.addActionListener((ActionEvent e) -> gerarRelatorio());
        btnImprimir.addActionListener((ActionEvent e) -> {
            try {
                txtRelatorio.print();
            } catch (PrinterException ex) {
                JOptionPane.showMessageDialog(this, "Erro ao imprimir: " + ex.getMessage());
            }
        });

        JPanel pnlBotoes = new JPanel();
        pnlBotoes.setBackground(new Color(245, 245, 245));
        pnlBotoes.add(btnGerarRelatorio);
        pnlBotoes.add(btnImprimir);

        add(pnlBotoes, BorderLayout.SOUTH);
    }

    private void gerarRelatorio() {
        List<Cliente> clientes = controller.listarClientes();
        List<Venda> vendas = controller.listarVendas();
        List<Computadores> computadores = controller.listarComputadores();

        StringBuilder relatorio = new StringBuilder();

        relatorio.append("📊 RELATÓRIO GERAL - SISTEMA DE COMPUTADORES 📊\n");
        relatorio.append("==============================================\n\n");

        relatorio.append("💵 Total de Vendas: ").append(calcularTotalVendas(vendas)).append(" MZN\n");
        relatorio.append("🧾 Nº de Vendas Registradas: ").append(vendas.size()).append("\n");
        relatorio.append("👤 Clientes Cadastrados: ").append(clientes.size()).append("\n");
        relatorio.append("💻 Computadores em Estoque: ").append(computadores.size()).append("\n");

        if (!clientes.isEmpty()) {
            relatorio.append("📈 Média de Vendas por Cliente: ")
                     .append(String.format("%.2f", (double) vendas.size() / clientes.size()))
                     .append("\n");
        }

        txtRelatorio.setText(relatorio.toString());
    }

    private double calcularTotalVendas(List<Venda> vendas) {
        double total = 0;
        for (Venda v : vendas) {
            total += v.getPrecoVenda(); // Certifique-se de que o método exista na classe Venda
        }
        return total;
    }

    private void estilizarBotao(JButton btn) {
        btn.setFocusPainted(false);
        btn.setFont(new Font("SansSerif", Font.BOLD, 13));
        btn.setBackground(new Color(60, 63, 65));
        btn.setForeground(Color.WHITE);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
    public PainelRelatorios(Controller controller) {
    this(); // chama o construtor padrão
    this.controller = controller;
}

}

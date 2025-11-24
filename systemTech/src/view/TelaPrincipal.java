package view;

import javax.swing.*;

import controller.Controller;
import view.PainelRelatorios;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TelaPrincipal extends JFrame {
    private JPanel painelConteudo;
    private Controller controller;

    public TelaPrincipal(Controller controller) {
        this.controller = controller;
        setTitle("SystemTech - Painel Principal");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel painelLateral = new JPanel();
        painelLateral.setLayout(new GridLayout(10, 1, 10, 10));
        painelLateral.setBackground(new Color(50, 50, 50));
        painelLateral.setPreferredSize(new Dimension(200, 0));

        JButton btnComputadores = new JButton("Gestão de Computadores");
        JButton btnClientes = new JButton("Gestão de Clientes");
        JButton btnVendas = new JButton("Gestão de Vendas");
        JButton btnRelatorios = new JButton("Relatórios");
        

        JButton btnSair = new JButton("Sair");

        painelLateral.add(btnComputadores);
        painelLateral.add(btnClientes);
        painelLateral.add(btnVendas);
        painelLateral.add(btnRelatorios);
        painelLateral.add(Box.createVerticalGlue());
        painelLateral.add(btnSair);

        painelConteudo = new JPanel(new BorderLayout());

        add(painelLateral, BorderLayout.WEST);
        add(painelConteudo, BorderLayout.CENTER);

        btnComputadores.addActionListener(e -> mostrarPainel(new PainelComputadores(controller)));
        //btnRelatorios.addActionListener(e -> mostrarPainel(new //PainelRelatorios(controller)));

        btnRelatorios.addActionListener(e -> mostrarPainel(new PainelRelatorios(controller)));

        btnClientes.addActionListener(e -> mostrarPainel(new PainelClientes(controller)));
        //btnVendas.addActionListener(e -> mostrarPainel(new PainelVendas(controller)));
        btnVendas.addActionListener(e -> {
    try {
        mostrarPainel(new PainelVendas(controller));
    } catch (Exception ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(this, "Erro ao carregar Painel de Vendas:\n" + ex.getMessage());
    }
});

        btnSair.addActionListener(e -> System.exit(0));

        setVisible(true);
    }

    private void mostrarPainel(JPanel novoPainel) {
        painelConteudo.removeAll();
        painelConteudo.add(novoPainel, BorderLayout.CENTER);
        painelConteudo.revalidate();
        painelConteudo.repaint();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TelaPrincipal(new Controller()));
    }
}
package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TelaLogin extends JFrame {

    public TelaLogin() {
        setTitle("Login do Sistema");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        // Painel principal com fundo cinzento
        JPanel painel = new JPanel();
        painel.setBackground(Color.DARK_GRAY);
        painel.setLayout(new GridBagLayout());

        // Layout com GridBag
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Título
        JLabel titulo = new JLabel("Acesso ao Sistema");
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        titulo.setForeground(Color.WHITE);
        gbc.gridwidth = 2;
        gbc.gridx = 0;
        gbc.gridy = 0;
        painel.add(titulo, gbc);

        // Campo usuário
        JLabel lblUsuario = new JLabel("Usuário:");
        lblUsuario.setForeground(Color.WHITE);
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = 1;
        painel.add(lblUsuario, gbc);

        JTextField txtUsuario = new JTextField();
        gbc.gridx = 1;
        gbc.gridy = 1;
        painel.add(txtUsuario, gbc);

        // Campo senha
        JLabel lblSenha = new JLabel("Senha:");
        lblSenha.setForeground(Color.WHITE);
        gbc.gridx = 0;
        gbc.gridy = 2;
        painel.add(lblSenha, gbc);

        JPasswordField txtSenha = new JPasswordField();
        gbc.gridx = 1;
        gbc.gridy = 2;
        painel.add(txtSenha, gbc);

        // Botões
        JButton btnEntrar = new JButton("Entrar");
        btnEntrar.setBackground(Color.BLACK);
        btnEntrar.setForeground(Color.WHITE);
        gbc.gridx = 0;
        gbc.gridy = 3;
        painel.add(btnEntrar, gbc);

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setBackground(Color.GRAY);
        btnCancelar.setForeground(Color.BLACK);
        gbc.gridx = 1;
        gbc.gridy = 3;
        painel.add(btnCancelar, gbc);

        // "Cadastrar"
        JButton btnCadastrar = new JButton("Cadastrar");
        btnCadastrar.setBorderPainted(false);
        btnCadastrar.setContentAreaFilled(false);
        btnCadastrar.setForeground(Color.LIGHT_GRAY);
        gbc.gridwidth = 2;
        gbc.gridx = 0;
        gbc.gridy = 4;
        painel.add(btnCadastrar, gbc);

        // Eventos
        btnCancelar.addActionListener(e -> System.exit(0));

       btnEntrar.addActionListener(e -> {
    String usuario = txtUsuario.getText();
    String senha = new String(txtSenha.getPassword());

    if (usuario.equalsIgnoreCase("Admin") && senha.equals("1234")) {
        // Login válido
        dispose(); // Fecha a tela de login

        // Inicia a tela principal
        SwingUtilities.invokeLater(() -> new TelaPrincipal(new controller.Controller()));
    } else {
        JOptionPane.showMessageDialog(this, "Usuário ou senha inválidos.", "Erro de Login", JOptionPane.ERROR_MESSAGE);
    }
});


        btnCadastrar.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Redirecionar para tela de cadastro...");
        });

        add(painel);
        setVisible(true);
    }

    public static void main(String[] args) {
        new TelaLogin();
    }
}


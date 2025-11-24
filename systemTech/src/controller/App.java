package controller;

import view.TelaLogin;

import javax.swing.SwingUtilities;

public class App {
    public static void main(String[] args) {
        // Garante que a interface seja iniciada na thread certa
        SwingUtilities.invokeLater(() -> {
            TelaLogin login = new TelaLogin();
            login.setVisible(true);
        });
    }
}

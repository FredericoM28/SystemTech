package Nr5;

import javax.swing.*;
import java.awt.*;

public class GraficoRecorrencia extends JPanel {

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        // Fundo branco
        setBackground(Color.WHITE);
        
        int width = getWidth();
        int height = getHeight();
        
        // Desenhar círculo
        g.setColor(Color.BLACK);
        g.fillOval(100, 50, 300, 300); // x, y, largura, altura

        
        int[] x1 = {100, 250, 250};
        int[] y1 = {200, 100, 300};
        g.setColor(Color.WHITE);
        g.fillPolygon(x1, y1, 3);
        
        // Desenhar triangulo 
        int[] x2 = {400, 250, 250};
        int[] y2 = {200, 100, 300};
        g.setColor(Color.WHITE);
        g.fillPolygon(x2, y2, 3);

        // Desenhar retângulo central com o texto
        g.setColor(Color.WHITE);
        g.fillRect(170, 180, 160, 40);
        g.setColor(Color.BLACK);
        g.drawRect(170, 180, 160, 40);
        
        // Escrever os textos dentro do retângulo
        g.setFont(new Font("Arial", Font.BOLD, 12));
        g.drawString("Nome: Frderico Madabula", 175, 195);
        g.drawString("Regime: P0s-Laboral", 175, 210);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Exame Recorrencia de FP - 2025");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 450);
        frame.setContentPane(new GraficoRecorrencia());
        frame.setVisible(true);
    }
}

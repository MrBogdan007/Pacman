package src;

import javax.swing.*;

public class App {
    public static void main(String[] args) {
        int rowCount = 21;
        int columnCount = 19;
        int tileSize = 32;
        int boardWidth = columnCount * tileSize;
        int boardHeigh = rowCount * tileSize;

        JFrame frame = new JFrame("PacMan");

        frame.setLocationRelativeTo(null);
        frame.setSize(boardWidth,boardHeigh);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        PacMan pacManGame = new PacMan();
        frame.add(pacManGame);
        frame.pack();
        frame.setVisible(true);
    }
}

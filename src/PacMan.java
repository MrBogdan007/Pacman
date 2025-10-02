package src;

import javax.swing.*;
import java.awt.*;

public class PacMan extends JPanel {
    private int rowCount = 21;
    private int columnCount = 19;
    private int tileSize = 32;
    private int boardWidth = columnCount * tileSize;
    private int boardHeigh = rowCount * tileSize;

    private Image wallImage;
    private Image blueGhostImage;
    private Image orangeGhostImage;
    private Image pinkGhostImage;
    private Image redGhostImage;

    private Image packmanUpImage;
    private Image packmanDownImage;
    private Image packmanLeftImage;
    private Image packmanRightImage;


    PacMan(){
        setPreferredSize(new Dimension(boardWidth,boardHeigh));
        setBackground(Color.black);
        wallImage = new ImageIcon(getClass().getResource("./img/wall.png")).getImage();
        blueGhostImage = new ImageIcon(getClass().getResource("./img/ghosts/blueGhost.png")).getImage();
        orangeGhostImage = new ImageIcon(getClass().getResource("./img/ghosts/orangeGhost.png")).getImage();
        pinkGhostImage = new ImageIcon(getClass().getResource("./img/ghosts/pinkGhost.png")).getImage();
        redGhostImage = new ImageIcon(getClass().getResource("./img/ghosts/redGhost.png")).getImage();

        packmanUpImage = new ImageIcon(getClass().getResource("./img/pacMan/packmanUp.png")).getImage();
        packmanDownImage = new ImageIcon(getClass().getResource("./img/pacMan/packmanDown.png")).getImage();
        packmanLeftImage = new ImageIcon(getClass().getResource("./img/pacMan/packmanLeft.png")).getImage();
        packmanRightImage = new ImageIcon(getClass().getResource("./img/pacMan/packmanRight.png")).getImage();

    }
}

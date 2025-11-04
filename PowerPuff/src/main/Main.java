package main;

import javax.swing.JFrame;
//import java.awt.*;

//Clasa "Main" creează o fereastră grafică și începe jocul prin intermediul obiectului GamePanel.
public class  Main {

    public static void main(String[] args) {

        JFrame window = new JFrame();
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setResizable(false);
        window.setTitle("PowerPuff Girls");


        GamePanel gamePanel = new GamePanel();
        window.add(gamePanel);

        window.pack();

        window.setLocationRelativeTo(null);
        window.setVisible(true);

        gamePanel.setupGame();
        gamePanel.startGameThread();


    }
}

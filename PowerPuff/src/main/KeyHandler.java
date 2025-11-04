
//Clasa KeyHandler gestionează evenimentele tastaturii și detectează apăsarea și eliberarea tastelor relevante pentru joc, permițând astfel controlul entităților și navigarea prin opțiunile de meniu în funcție de starea curentă a jocului.

package main;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyHandler implements KeyListener {

    public boolean upPressed, downPressed, leftPressed, rightPressed;
    public GamePanel gp;
    public UI ui;
    public boolean enterPressed;

    public KeyHandler(GamePanel gp, UI ui) {
        this.gp = gp;
        this.ui = ui;
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();

        //title state
        if (gp.gameState == gp.titleState) {
            if (code == KeyEvent.VK_W) {
                ui.commandNum--;
                if (ui.commandNum < 0) {
                    ui.commandNum = 0;
                }
            }
            if (code == KeyEvent.VK_S) {
                ui.commandNum++;
                if (ui.commandNum > 2) {
                    ui.commandNum = 2;
                }
            }
            if (gp.gameState == gp.titleState){
                if (code == KeyEvent.VK_ENTER){
                    if (gp.ui.commandNum == 0){
                        gp.gameState = GamePanel.playState;
                    }
                    else if (gp.ui.commandNum == 1){
                        //for load
                    }
                    else if (gp.ui.commandNum == 2){
                        System.exit(0);
                    }


                }
            }
            else{
                if (code == KeyEvent.VK_ENTER) {

                }
            }

        }

        if(code == KeyEvent.VK_W){
            upPressed = true;
        }
        if(code == KeyEvent.VK_S){
            downPressed = true;
        }
        if(code == KeyEvent.VK_A){
            leftPressed = true;
        }
        if(code == KeyEvent.VK_D){
            rightPressed = true;
        }

    }

    @Override
    public void keyReleased(KeyEvent e) {
        int code = e.getKeyCode();

        if(code == KeyEvent.VK_W ){
            upPressed = false;
        }
        if(code == KeyEvent.VK_S){
            downPressed = false;
        }
        if(code == KeyEvent.VK_A){
            leftPressed = false;
        }
        if(code == KeyEvent.VK_D){
            rightPressed = false;
        }
    }
    public boolean isAnyKeyPressed() {
        return upPressed || downPressed || leftPressed || rightPressed;
    }

}

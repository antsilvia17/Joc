
//Clasa UI gestionează afișarea elementelor interfeței utilizator în joc, precum și gestionarea mesajelor și stării jocului.

package main;

import object.Heart_Object;
import object.Key_Object;
import object.NObject;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.text.DecimalFormat;

public class UI {
    GamePanel gp;
    Font arial_40, arial_80B;
    BufferedImage keyImage;
    BufferedImage fullheart, blankheart;
    public boolean messageOn = false;
    public String message = "";
    int messageCounter = 0;
    public boolean gameFinished = false;
    double playTime;
    DecimalFormat dFormat = new DecimalFormat("#0");
    public int commandNum = 0;

    public UI(GamePanel gp){
        this.gp = gp;
        arial_40 = new Font("Arial",Font.PLAIN, 40);
        arial_80B = new Font("Arial",Font.BOLD, 80);
        Key_Object key = new Key_Object();
        keyImage = key.image;

        //create hud obj
        NObject heart = new Heart_Object();
        fullheart = heart.image;
        blankheart = heart.image2;
    }

    public void showMessage(String text){
        message = text;
        messageOn = true;
    }

    public void draw(Graphics2D g2){

        //Title State
        if(gp.gameState == gp.titleState){
            drawTitleScreen(g2);
        }else {
            if(gameFinished){

                g2.setFont(arial_80B);
                g2.setColor(Color.pink);

                String text;
                int textLength;
                int x;
                int y;

                text = "You Won";
                textLength = (int)g2.getFontMetrics().getStringBounds(text, g2).getWidth();

                x = gp.screenWidth/2 - textLength/2;
                y = gp.screenHeight/2 - (gp.tileSize*3);
                g2.drawString(text, x, y);

                text = "Your time is:"+ dFormat.format(playTime) + "!";
                textLength = (int)g2.getFontMetrics().getStringBounds(text, g2).getWidth();

                x = gp.screenWidth/2 - textLength/2;
                y = gp.screenHeight/2 + (gp.tileSize*4);
                g2.drawString(text, x, y);

                gp.gameThread = null;

            }
            else {
                g2.setFont(arial_40);
                g2.setColor(Color.white);
                g2.drawImage(keyImage, gp.tileSize/2, gp.tileSize/2, gp.tileSize, gp.tileSize, null);

                g2.drawString("x "+ gp.player.hasKey, 70, 60);

                playTime +=(double)0.5/60;
                g2.drawString("Time:"+ dFormat.format(playTime), gp.tileSize*11, 65);

                //Message
                if(messageOn){
                    g2.setColor(Color.red);
                    g2.drawString(message,150, 60);

                    messageCounter++;

                    if(messageCounter > 120){
                        messageCounter = 0;
                        messageOn = false;
                    }
                }
            }
        }
        if (gp.gameState == gp.playState)
        {
            drawPlayerLife(g2);
        }

        //Game over
        if(gp.gameState == gp.gameOverState){
            drawGameOverScreen(g2);
        }

    }
    public void drawGameOverScreen(Graphics2D g2){
        g2.setColor(new Color(0,0,0,150));
        g2.fillRect(0,0, gp.screenWidth, gp.screenHeight);

        int x;
        int y;
        x=gp.tileSize*2;
        y=gp.tileSize*6;
        String text;
        g2.setFont(g2.getFont().deriveFont(Font.BOLD, 110f));

        text = "Game Over";

        g2.setColor(Color.red);
        g2.drawString(text, x, y);

    }
    public void drawPlayerLife(Graphics2D g2){
        int x = gp.tileSize*3;
        int y = gp.tileSize/20;
        int i = 0;

        //draw max life
        while(i<gp.player.maxLife){
            g2.drawImage(blankheart, x, y, null);
            i++;
            x += gp.tileSize;
        }

        //reset
        x = gp.tileSize*3;
        y = gp.tileSize/20;
        i = 0;

        //draw current life
        while(i<gp.player.Life){
            g2.drawImage(fullheart, x, y, null);
            i++;
            x +=gp.tileSize;
        }
    }

    public void drawTitleScreen(Graphics2D g2){
        //Title Name
        g2.setFont(g2.getFont().deriveFont(Font.BOLD,96F));
        String text = "PowerPuff";
        int x = gp.tileSize*3;
        int y = gp.tileSize*3;
        g2.drawString(text, x, y);

        //Menu
        g2.setFont(g2.getFont().deriveFont(Font.BOLD, 48F));

        String text1 = "New Game";
        x = gp.tileSize*6;
        y += gp.tileSize*3;
        g2.drawString(text1, x, y);
        if(commandNum == 0){
            g2.drawString(">", x-gp.tileSize, y);
        }

        String text2 = "Load Game";
        x = gp.tileSize*6;
        y += gp.tileSize;
        g2.drawString(text2, x, y);
        if(commandNum == 1){
            g2.drawString(">", x-gp.tileSize, y);
        }

        String text3 = "Quit";
        x = gp.tileSize*6;
        y += gp.tileSize;
        g2.drawString(text3, x, y);
        if(commandNum == 2){
            g2.drawString(">", x-gp.tileSize, y);
        }
    }
}

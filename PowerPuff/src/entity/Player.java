
//Clasa "Player" reprezintă jucătorul și gestionează mișcarea, atacul și interacțiunea cu obiectele și NPC-urile din lumea jocului.

package entity;

import main.GamePanel;
import main.KeyHandler;

import javax.imageio.ImageIO;
import java.awt.*;
//import java.awt.image.BufferedImage;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;



public class Player extends Entity{
    KeyHandler keyH;
    public int hasKey = 0;
    public int hasCoin = 0;


    public Player(GamePanel gp, KeyHandler keyH){
        super(gp);
        this.keyH = keyH;

        solidArea = new Rectangle(8, 16, 32, 32);

        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;

        setDefaultValues();
        getPlayerImage();
        getPlayerAttackImage();
    }
    public void setDefaultValues(){
        x=100;
        y=100;
        speed=4;
        direction= "down";

        //player status
        maxLife = 3;
        Life = maxLife;
    }



    public void getPlayerImage() {
        try {
            InputStream is = getClass().getResourceAsStream("/susjos.png");
            if (is != null) {
                up = ImageIO.read(Objects.requireNonNull(is));
            } else {
                System.err.println("Resource not found: /player/susjos.png");
            }
            is = getClass().getResourceAsStream("/susjos.png");
            if (is != null) {
                down = ImageIO.read(Objects.requireNonNull(is));
            } else {
                System.err.println("Resource not found: /player/susjos.png");
            }
            is = getClass().getResourceAsStream("/stangadreapta.png");
            if (is != null) {
                right = ImageIO.read(Objects.requireNonNull(is));
            } else {
                System.err.println("Resource not found: /player/stangadreapta.png");
            }
            is = getClass().getResourceAsStream("/stangadreapta.png");
            if (is != null) {
                left = ImageIO.read(Objects.requireNonNull(is));
            } else {
                System.err.println("Resource not found: /player/stangadreapta.png");
            }
        } catch (IOException e) {
            System.err.println("Error reading player image: " + e.getMessage());
        }
    }

    public void getPlayerAttackImage(){
        try {
            InputStream is = getClass().getResourceAsStream("/atacsus.png");
            if (is != null) {
                attackup = ImageIO.read(Objects.requireNonNull(is));
            } else {
                System.err.println("Resource not found: /player/atacsus.png");
            }
            is = getClass().getResourceAsStream("/atacjos.png");
            if (is != null) {
                attackdown = ImageIO.read(Objects.requireNonNull(is));
            } else {
                System.err.println("Resource not found: /player/atacjos.png");
            }
            is = getClass().getResourceAsStream("/atacstanga.png");
            if (is != null) {
                attackleft = ImageIO.read(Objects.requireNonNull(is));
            } else {
                System.err.println("Resource not found: /player/atacstanga.png");
            }
            is = getClass().getResourceAsStream("/atacdreapta.png");
            if (is != null) {
                attackright = ImageIO.read(Objects.requireNonNull(is));
            } else {
                System.err.println("Resource not found: /player/atacdreapta.png");
            }
        } catch (IOException e) {
            System.err.println("Error reading playerattack image: " + e.getMessage());
        }

    }


    public void update(){
        if(keyH.enterPressed){
            if(keyH.upPressed){
                direction = "attackup";
            }
            else if(keyH.downPressed){
                direction = "attackdown";
            }
            else if(keyH.leftPressed){
                direction = "attackleft";
            }
            else if(keyH.rightPressed){
                direction = "attackright";
            }
        }
        else{
            if(keyH.upPressed){
                direction = "up";
            }
            else if(keyH.downPressed){
                direction = "down";
            }
            else if(keyH.leftPressed){
                direction = "left";
            }
            else if(keyH.rightPressed){
                direction = "right";
            }
        }



        // check tile collision
        collisionOn = false;
        gp.cCheck.checkTile(this);

        //check object collision
        int objIndex = gp.cCheck.checkObject(this, true);
        pickUpObject(objIndex);

        //check NPC collision
        int npcIndex = gp.cCheck.checkEntity(this, gp.npc);
        contactNPC(npcIndex);

        //check event
        gp.eHandler.checkEvent();


        //if collision is false, player can move
        if(!collisionOn){
            switch (direction) {
                case "up" -> y -= speed;
                case "down" -> y += speed;
                case "left" -> x -= speed;
                case "right" -> x += speed;
            }
        }
        if(invincible){
            invincibleCounter++;
            if (invincibleCounter>60){
                invincible = false;
                invincibleCounter = 0;
            }
        }
        if(attacking){
            attacking();
        }

        if(Life <= 0){
            gp.gameState = gp.gameOverState;
            gp.ui.gameFinished = true;
        }


    }

    public void attacking() {
        BufferedImage attackImage = switch (direction){
            case "up" -> attackup;
            case "down" -> attackdown;
            case "left" -> attackleft;
            case "right" -> attackright;
            default -> null;
        };


        Graphics2D g2 = (Graphics2D) gp.getGraphics();
        g2.drawImage(attackImage, x, y, gp.tileSize, gp.tileSize, null);
    }

    public void draw(Graphics2D g2, GamePanel gamePanel) {
        BufferedImage image;

        if (attacking) {
            attacking();
        } else {
            image = switch (direction) {
                case "up" -> up;
                case "down" -> down;
                case "left" -> left;
                case "right" -> right;
                default -> null;
            };

            g2.drawImage(image, x, y, gp.tileSize, gp.tileSize, null);
        }
    }



    public void pickUpObject(int i){

        if (i != 999){
            if(gp.currentMap == 0){
                String objectName = gp.obj[gp.currentMap][i].name;
                switch(objectName){
                    case"Key":
                        hasKey++;
                        gp.obj[gp.currentMap][i] = null;
                        gp.ui.showMessage("You got a key!");
                        break;
                    case"Coin":
                        hasCoin++;
                        gp.obj[gp.currentMap][i] = null;
                        System.out.println("coin:"+hasCoin);
                        break;
                    case"Cage":
                        if(hasKey >= 3) {
                            gp.obj[gp.currentMap][i] = null;
                            gp.ui.showMessage("You opened the cage!");
                        }
                        else{
                            gp.ui.showMessage("You need a key!");
                        }
                        break;
                    case "Mayor":
                        gp.ui.gameFinished = true;
                        break;
                }
            }
            if (gp.currentMap == 1){
                String objectName = gp.obj[gp.currentMap][i].name;
                switch(objectName){
                    case"Key":
                        hasKey++;
                        gp.obj[gp.currentMap][i] = null;
                        gp.ui.showMessage("You got a key!");
                        break;
                    case"Coin":
                        hasCoin++;
                        gp.obj[gp.currentMap][i] = null;
                        System.out.println("coin:"+hasCoin);
                        break;
                    case"Cage":
                        if(hasKey >= 6) {
                            gp.obj[gp.currentMap][i] = null;
                            gp.ui.showMessage("You opened the cage!");
                        }
                        else{
                            gp.ui.showMessage("You need a key!");
                        }
                        break;
                    case "Mayor":
                        gp.ui.gameFinished = true;
                        break;
                }
            }
            if (gp.currentMap == 2){
                String objectName = gp.obj[gp.currentMap][i].name;
                switch(objectName){
                    case"Key":
                        hasKey++;
                        gp.obj[gp.currentMap][i] = null;
                        gp.ui.showMessage("You got a key!");
                        break;
                    case"Coin":
                        hasCoin++;
                        gp.obj[gp.currentMap][i] = null;
                        System.out.println("coin:"+hasCoin);
                        break;
                    case"Cage":
                        if(hasKey >= 9) {
                            gp.obj[gp.currentMap][i] = null;
                            gp.ui.showMessage("You opened the cage!");
                            gp.ui.gameFinished = true;
                        }
                        else{
                            gp.ui.showMessage("You need a key!");
                        }
                        break;
                    case "Mayor":
                        gp.ui.gameFinished = true;
                        break;
                }
            }

        }
    }

    public void contactNPC(int i){
        if (gp.keyH.enterPressed){
            attacking = true;
        }
        if(i != 999){
            if (!invincible){
                Life--;
                invincible = true;
            }
        }
    }
}


//Clasa "Entity" este o clasă de bază pentru entitățile din joc și conține metode și variabile generale pentru gestionarea poziției, mișcării și coliziunilor

package entity;

import main.GamePanel;
import main.KeyHandler;


import java.awt.*;
import java.awt.image.BufferedImage;

public class Entity {
    KeyHandler keyH;
    GamePanel gp;
    public int x, y;
    public int speed;

    public BufferedImage up, down, left, right;
    public BufferedImage attackup, attackdown, attackleft, attackright;
    public String direction;

    public Rectangle solidArea = new Rectangle(0, 0, 48, 48);
    public int solidAreaDefaultX, solidAreaDefaultY;

    public boolean invincible = false;
    public int invincibleCounter = 0;

    public boolean collisionOn = false;
    boolean attacking = false;

    public int actionLockCounter =0;
    public int type;

    //character status
    public int maxLife;
    public int Life;

    public Entity(GamePanel gp) {
        this.gp = gp;

    }

    public void setAction(){}

    public void draw(Graphics2D g2, GamePanel gamePanel){

        BufferedImage image = null;
        BufferedImage attackimage;
        if (attacking) {
            attackimage = switch (direction) {
                case "up" -> attackup;
                case "down" -> attackdown;
                case "left" -> attackleft;
                case "right" -> attackright;
                default -> null;
            };
            g2.drawImage(attackimage, x, y, gp.tileSize, gp.tileSize, null);
        } else {
            image = switch (direction) {
                case "up" -> up;
                case "down" -> down;
                case "left" -> left;
                case "right" -> right;
                default -> null;
            };
        }

        g2.drawImage(image, x, y, gp.tileSize, gp.tileSize, null);


    }
    public void update() {
        setAction();
        collisionOn = false;
        gp.cCheck.checkTile(this);
        gp.cCheck.checkObject(this, false);
        //gp.cCheck.checkEntity(this, gp.npc);
        gp.cCheck.checkPlayer(this);
        boolean contactPlayer = gp.cCheck.checkPlayer(this);

        if (this.type == 2 && contactPlayer){
            if (!gp.player.invincible){
                gp.player.Life--;
                gp.player.invincible = true;
            }
        }
        if(!collisionOn) {
            switch (direction) {
                case "up" -> y -= speed;
                case "down" -> y += speed;
                case "left" -> x -= speed;
                case "right" -> x += speed;
            }
        }

    }

}

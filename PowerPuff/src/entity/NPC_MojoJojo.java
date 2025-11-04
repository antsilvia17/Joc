
//Clasa "NPC_MojoJojo" definește comportamentul specific al personajului NPC Mojo Jojo în joc

package entity;

import main.GamePanel;


import javax.imageio.ImageIO;
//import java.awt.*;
//import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;
import java.util.Random;

public class NPC_MojoJojo extends Entity{

    public NPC_MojoJojo(GamePanel gp){
        super(gp);

        type = 2;
        direction = "down";
        speed = 1;
        maxLife = 6;
        Life = maxLife;

        getMojoJojoImage();

    }
    public void getMojoJojoImage() {
        try {
            InputStream is = getClass().getResourceAsStream("/MojoJojo.png");
            if (is != null) {
                up = ImageIO.read(Objects.requireNonNull(is));

            } else {
                System.err.println("Resource not found: /MojoJojo.png");
            }
            is = getClass().getResourceAsStream("/MojoJojo.png");
            if (is != null) {
                down = ImageIO.read(Objects.requireNonNull(is));
            } else {
                System.err.println("Resource not found: MojoJojo.png");
            }
            is = getClass().getResourceAsStream("/MojoJojo.png");
            if (is != null) {
                left = ImageIO.read(Objects.requireNonNull(is));
            } else {
                System.err.println("Resource not found: /MojoJojo.png");
            }
            is = getClass().getResourceAsStream("/MojoJojo.png");
            if (is != null) {
                right = ImageIO.read(Objects.requireNonNull(is));
            } else {
                System.err.println("Resource not found: /MojoJojo.png");
            }
        } catch (IOException e) {
            System.err.println("Error reading MojoJojo image: " + e.getMessage());
        }
    }
    public void setAction(){
        actionLockCounter ++;

        if(actionLockCounter==40){
            Random random = new Random();
            int i = random.nextInt(100)+1;  // pick up a number from 1 to 100
            if(i<=25){
                direction = "up";
            }

            if(i>25 && i<= 50){
                direction = "down";
            }

            if(i>50 && i<= 75){
                direction = "left";
            }

            if(i>75){
                direction = "right";
            }
            actionLockCounter = 0;
        }
    }

}

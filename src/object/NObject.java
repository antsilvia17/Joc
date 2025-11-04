
//Clasa NObject reprezintă un obiect generic din joc, cu funcționalități de desenare și gestionare a coliziunilor, și este utilizată pentru a crea și manipula obiecte în cadrul jocului

package object;

import main.GamePanel;

import java.awt.*;
import java.awt.image.BufferedImage;

public class NObject {
    public BufferedImage image, image2;
    public String name;
    public boolean collision = false;
    public int X, Y;
    public Rectangle solidArea = new Rectangle(0, 0, 48, 48);
    public int solidAreaDefaultX = 0;
    public int solidAreaDefaultY = 0;
    public  void draw(Graphics2D g2, GamePanel gp){
        g2.drawImage(image, X, Y, gp.tileSize, gp.tileSize, null);

    }
}

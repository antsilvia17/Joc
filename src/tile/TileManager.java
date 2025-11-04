
//Clasa TileManager este responsabilă de gestionarea și afișarea hărții jocului, compusă dintr-o grilă de tile-uri. Ea se ocupă de încărcarea imaginilor tile-urilor și a numerelor asociate acestora din fișierele de hartă. Această clasă este folosită în cadrul clasei GamePanel pentru a desena harta jocului.

package tile;


import main.GamePanel;

import javax.imageio.ImageIO;
import javax.imageio.stream.ImageInputStream;
import java.awt.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class TileManager {
    GamePanel gp;
    public Tile[] tile;
    public int[][][] mapTileNum;

    public TileManager(GamePanel gp){
        this.gp = gp;
        tile = new Tile[10];
        mapTileNum = new int[gp.maxMap][gp.maxScreenCol][gp.maxScreenRow];
        getTileImage();
        loadMap("/map.txt", 0);
        loadMap("/map2.txt", 1);
        loadMap("/map3.txt", 2);
    }

    public void getTileImage() {
        try {
            tile[0] = new Tile();
            InputStream is1 = getClass().getResourceAsStream("/iarba.png");
            if (is1 != null) {
                ImageInputStream stream1 = ImageIO.createImageInputStream(is1);
                tile[0].image = ImageIO.read(stream1);
            }

            tile[1] = new Tile();
            InputStream is2 = getClass().getResourceAsStream("/apa.png");
            if (is2 != null) {
                ImageInputStream stream2 = ImageIO.createImageInputStream(is2);
                tile[1].image = ImageIO.read(stream2);
            }
            tile[1].collision = true;


            tile[2] = new Tile();
            InputStream is3 = getClass().getResourceAsStream("/perete.png");
            if (is3 != null) {
                ImageInputStream stream3 = ImageIO.createImageInputStream(is3);
                tile[2].image = ImageIO.read(stream3);
            }
            tile[2].collision = true;

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void loadMap(String filePath, int map) {
        try {
            InputStream is = getClass().getResourceAsStream(filePath);
            BufferedReader br = new BufferedReader(new InputStreamReader(is));

            int col = 0;
            int row = 0;

            String line;
            while ((line = br.readLine()) != null && row < gp.maxScreenRow) {
                String[] numbers = line.split(" ");
                for (col = 0; col < gp.maxScreenCol && col < numbers.length; col++) {
                    int num = Integer.parseInt(numbers[col]);
                    mapTileNum[map][col][row] = num;
                    System.out.print(num + " ");
                }
                System.out.println();
                row++;
                col = 0;
            }

            br.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void draw(Graphics2D g2) {

        int col = 0;
        int row = 0;
        int x = 0;
        int y = 0;

        while(col < gp.maxScreenCol && row < gp.maxScreenRow){
            int tileNum = mapTileNum[gp.currentMap][col][row];
            g2.drawImage(tile[tileNum].image, x, y, gp.tileSize, gp.tileSize, null);
            col++;
            x += gp.tileSize;

            if(col == gp.maxScreenCol){
                col = 0;
                x = 0;
                row++;
                y += gp.tileSize;
            }
        }
    }
}

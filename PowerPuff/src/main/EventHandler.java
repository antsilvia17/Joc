
//Clasa EventHandler gestionează evenimentele care apar în joc și aplică efectele corespunzătoare asupra jucătorului sau a mediului de joc în funcție de interacțiunile detectate.

package main;

import java.awt.*;

public class EventHandler {
    GamePanel gp;
    Rectangle eventRect[][][];
    int eventRectDefaultX, eventRectDefaultY;
    private int hitCount = 0;

    public EventHandler(GamePanel gp){
        this.gp = gp;

        eventRect = new Rectangle[gp.maxMap][gp.maxScreenCol][gp.maxScreenRow];
        int map = 0;
        int col = 0;
        int row = 0;
        while(map < gp.maxMap && col < gp.maxScreenCol && row < gp.maxScreenRow){
            eventRect[map][col][row] = new Rectangle();
            eventRect[map][col][row].x = 23;
            eventRect[map][col][row].y = 23;
            eventRect[map][col][row].width = gp.tileSize;
            eventRect[map][col][row].height = gp.tileSize;
            eventRectDefaultX = eventRect[map][col][row].x;
            eventRectDefaultY = eventRect[map][col][row].y;

            col++;
            if (col == gp.maxScreenCol){
                col = 0;
                row++;

                if (row == gp.maxScreenRow){
                    row = 0;
                    map++;
                }
            }
        }

    }

    public void checkEvent(){

        if(hit(0, 0, 0,"any") ){
            hitCount++;
            //event happens
            damagePit();
        }

        if (hit(0, 14, 9, "any")) {
            teleport(1, 3, 4);
        }
        if (hit(1, 14, 9, "any")) {
            teleport(2, 3, 4);
        }


    }
    public void teleport(int map, int col, int row){

        System.out.println("Teleporting to map: " + map + ", col: " + col + ", row: " + row);
        gp.currentMap = map;
        gp.player.x = gp.tileSize * col;
        gp.player.y = gp.tileSize * row;

    }

    public void damagePit(){
        gp.player.Life--;

    }

    public boolean hit(int map, int col, int row, String reqDirection){
        boolean hit = false;

        if(map == gp.currentMap && (gp.currentMap==0 || gp.currentMap == 1 || gp.currentMap ==2) ){
            gp.player.solidArea.x = gp.player.x + gp.player.solidArea.x;
            gp.player.solidArea.y = gp.player.y + gp.player.solidArea.y;
            eventRect[map][col][row].x = col*gp.tileSize + eventRect[map][col][row].x;
            eventRect[map][col][row].y = row*gp.tileSize + eventRect[map][col][row].y;

            if(gp.player.solidArea.intersects(eventRect[map][col][row])){
                if(gp.player.direction.contentEquals(reqDirection) || reqDirection.contentEquals("any")){
                    hit = true;
                }
            }

            gp.player.solidArea.x = gp.player.solidAreaDefaultX;
            gp.player.solidArea.y = gp.player.solidAreaDefaultY;
            eventRect[map][col][row].x = eventRectDefaultX;
            eventRect[map][col][row].y = eventRectDefaultY;
        }


        return hit;
    }


}

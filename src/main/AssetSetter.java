
//Clasa "AssetSetter" se ocupă de setarea și plasarea obiectelor și NPC-urilor în joc, pentru a le face disponibile și interacționabile în timpul desfășurării jocului.

package main;

import entity.NPC_MojoJojo;
import object.Cage_Object;
import object.Coin_Object;
import object.Key_Object;
import object.Mayor_Object;

public class AssetSetter {

    GamePanel gp;
    public AssetSetter(GamePanel gp){
        this.gp = gp;
    }
    public void setObject(){
        int mapNum = 0;
        gp.obj[mapNum][0] = new Key_Object();
        gp.obj[mapNum][0].X = 4*gp.tileSize;
        gp.obj[mapNum][0].Y = 9*gp.tileSize;

        gp.obj[mapNum][1] = new Key_Object();
        gp.obj[mapNum][1].X = 11*gp.tileSize;
        gp.obj[mapNum][1].Y = 3*gp.tileSize;

        gp.obj[mapNum][2] = new Key_Object();
        gp.obj[mapNum][2].X = 6*gp.tileSize;
        gp.obj[mapNum][2].Y = 6*gp.tileSize;

        gp.obj[mapNum][3] = new Coin_Object();
        gp.obj[mapNum][3].X = 8*gp.tileSize;
        gp.obj[mapNum][3].Y = gp.tileSize;

        gp.obj[mapNum][4] = new Mayor_Object();
        gp.obj[mapNum][4].X = 14*gp.tileSize;
        gp.obj[mapNum][4].Y = 10*gp.tileSize;

        gp.obj[mapNum][5] = new Cage_Object();
        gp.obj[mapNum][5].X = 14*gp.tileSize;
        gp.obj[mapNum][5].Y = 9*gp.tileSize;

        mapNum = 1;

        gp.obj[mapNum][6] = new Key_Object();
        gp.obj[mapNum][6].X = 13*gp.tileSize;
        gp.obj[mapNum][6].Y = 4*gp.tileSize;

        gp.obj[mapNum][7] = new Key_Object();
        gp.obj[mapNum][7].X = 2*gp.tileSize;
        gp.obj[mapNum][7].Y = 8*gp.tileSize;

        gp.obj[mapNum][8] = new Key_Object();
        gp.obj[mapNum][8].X = 4*gp.tileSize;
        gp.obj[mapNum][8].Y = 9*gp.tileSize;

        gp.obj[mapNum][9] = new Mayor_Object();
        gp.obj[mapNum][9].X = 14*gp.tileSize;
        gp.obj[mapNum][9].Y = 10*gp.tileSize;

        gp.obj[mapNum][10] = new Cage_Object();
        gp.obj[mapNum][10].X = 14*gp.tileSize;
        gp.obj[mapNum][10].Y = 9*gp.tileSize;

        gp.obj[mapNum][11] = new Coin_Object();
        gp.obj[mapNum][11].X = 8*gp.tileSize;
        gp.obj[mapNum][11].Y = 7*gp.tileSize;

        mapNum = 2;
        gp.obj[mapNum][12] = new Mayor_Object();
        gp.obj[mapNum][12].X = 14*gp.tileSize;
        gp.obj[mapNum][12].Y = 10*gp.tileSize;

        gp.obj[mapNum][13] = new Cage_Object();
        gp.obj[mapNum][13].X = 14*gp.tileSize;
        gp.obj[mapNum][13].Y = 9*gp.tileSize;

        gp.obj[mapNum][14] = new Coin_Object();
        gp.obj[mapNum][14].X = 8*gp.tileSize;
        gp.obj[mapNum][14].Y = 7*gp.tileSize;

        gp.obj[mapNum][15] = new Key_Object();
        gp.obj[mapNum][15].X = gp.tileSize;
        gp.obj[mapNum][15].Y = 4*gp.tileSize;

        gp.obj[mapNum][16] = new Key_Object();
        gp.obj[mapNum][16].X = 7*gp.tileSize;
        gp.obj[mapNum][16].Y = 4*gp.tileSize;

        gp.obj[mapNum][17] = new Key_Object();
        gp.obj[mapNum][17].X = 14*gp.tileSize;
        gp.obj[mapNum][17].Y = gp.tileSize;


    }

    public void setNPC(){
        int mapNum = 0;
        gp.npc[mapNum][0] = new NPC_MojoJojo(gp);
        gp.npc[mapNum][0].x = 8*gp.tileSize;
        gp.npc[mapNum][0].y = 9*gp.tileSize;

        mapNum = 1;
        gp.npc[mapNum][0] = new NPC_MojoJojo(gp);
        gp.npc[mapNum][0].x = 8*gp.tileSize;
        gp.npc[mapNum][0].y = 9*gp.tileSize;

        mapNum = 2;
        gp.npc[mapNum][0] = new NPC_MojoJojo(gp);
        gp.npc[mapNum][0].x = 8*gp.tileSize;
        gp.npc[mapNum][0].y = 9*gp.tileSize;

    }
}


//Clasa GamePanel este responsabilă de gestionarea afișării, actualizării și logicii jocului, inclusiv gestionarea stării jocului și a entităților sale, precum și interacțiunea cu utilizatorul prin intermediul tastaturii.

package main;

//import java.awt.*;
import entity.Entity;
import entity.NPC_MojoJojo;
import entity.Player;
import object.NObject;
import tile.TileManager;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.swing.JPanel;

public class GamePanel extends JPanel implements Runnable{

    // SCREEN SETTINGS
    final int originalTileSize = 16;   //16x16 tile
    final int scale = 3;

    public final int tileSize = originalTileSize * scale; //48x48 tile
    public final int maxScreenCol = 16;
    public final int maxScreenRow = 12;
    public final int maxMap = 5;
    public int currentMap = 0;
    public final int screenWidth = tileSize * maxScreenCol;  //768 pixels
    public final int screenHeight = tileSize * maxScreenRow; //576 pixels

    // FPS
    int FPS = 60;

    public TileManager tileM = new TileManager(this);
    public UI ui = new UI(this);
    public KeyHandler keyH = new KeyHandler(this, ui);


    public CollisionC cCheck = new CollisionC(this);
    public AssetSetter aSetter = new AssetSetter(this);

    public EventHandler eHandler = new EventHandler(this);

    //Entity and object
    public Player player = new Player(this,keyH);
    public NObject obj[][] = new NObject[maxMap][30];
    public NPC_MojoJojo npc[][]= new NPC_MojoJojo[maxMap][3];

    //Game State
    public int gameState;
    public final int titleState = 0;
    public static final int playState = 1;
    public final int gameOverState = 3;


    Thread gameThread;



    public GamePanel(){
        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        this.setBackground(Color.pink);
        this.setDoubleBuffered(true);
        this.addKeyListener(keyH);
        this.setFocusable(true);
    }

    public void setupGame(){
        aSetter.setObject();
        aSetter.setNPC();
        gameState = titleState;
    }

    public void startGameThread(){
        gameThread = new Thread(this);
        gameThread.start();
    }
    @Override

    public void run(){
        double drawInterval = 1000000000.0/FPS;
        double delta = 0;
        long lastTime = System.nanoTime();
        long currentTime;

        while(gameThread != null){
            currentTime = System.nanoTime();
            delta += (currentTime - lastTime) / drawInterval;
            lastTime = currentTime;

            if(delta >= 1){
                update();
                repaint();
                delta--;
            }

        }
        try {
            Connection connection = DriverManager.getConnection("jdbc:sqlite:joc.db");
            String insertQuery = "INSERT INTO PowerPuff (Scor) VALUES (?)";
            PreparedStatement preparedStatement = connection.prepareStatement(insertQuery);
            preparedStatement.setDouble(1, ui.playTime); // sau scorul tău actual
            preparedStatement.executeUpdate();
            preparedStatement.close();
            connection.close();
            System.out.println("Scorul a fost înregistrat în baza de date.");
        } catch (SQLException e) {
            System.out.println("Eroare la înregistrarea scorului în baza de date: " + e.getMessage());
        }
    }

    public void update(){
        if (keyH.isAnyKeyPressed()) {
            player.update();
        }
        //npc
        for (NPC_MojoJojo[] npcMojoJojo : npc) {
            if (npc[currentMap][0] != null) {
                npc[currentMap][0].update();
            }
            //npcMojoJojo[currentMap].update();
        }


    }

    public void paintComponent(Graphics g){
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D)g;

        //Title Screen
        if (gameState == titleState){
            ui.draw(g2);

        }
        //others
        else {
            //Tile
            tileM.draw(g2);
            //Object
            for(int i = 0; i < obj[1].length; i++){
                if(obj[currentMap][i] != null)
                {
                    obj[currentMap][i].draw(g2, this);
                }
            }

            //NPC
            for(int i=0; i < npc[1].length; i++){
                if(npc[currentMap][i] != null){
                    npc[currentMap][i].draw(g2, this);
                }
            }

            //Player
            player.draw(g2, this);


            //UI
            ui.draw(g2);

        }
        g2.dispose();
    }

}

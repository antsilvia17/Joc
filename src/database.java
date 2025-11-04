import java.sql.*;
public class database {
    public static void main(String[] args) {
            Connection c = null;
            Statement stmt = null;
            try {
                Class.forName("org.sqlite.JDBC");
                c = DriverManager.getConnection("jdbc:sqlite:joc.db");
                stmt = c.createStatement();
                int playTime = 100; // Scorul obținut în joc

                // Inserare scor în baza de date
                String sql = "INSERT INTO PowerPuff (playTime) VALUES (" + playTime + ")";
                stmt.executeUpdate(sql);

                stmt.close();
                c.close();

            } catch ( Exception e ) {
                System.err.println( e.getClass().getName() + ": " + e.getMessage() );
                System.exit(0);
            }
            System.out.println("Opened database successfully");


    }
}

//Clasa Heart_Object definește un obiect specific "Heart" (inima) în joc, cu doua imagini asociate.Este utilizată pentru a crea și manipula obiecte de acest tip in cadrul jocului, inclusiv afișarea inimelor pline și goale în interfața utilizatorului.

package object;

import javax.imageio.ImageIO;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;

public class Heart_Object extends NObject{
    public Heart_Object(){
        name = "Heart";
        try{
            InputStream is = getClass().getResourceAsStream("/fullheart.png");
            if (is != null) {
                image = ImageIO.read(Objects.requireNonNull(is));
            } else {
                System.err.println("Resource not found: /player/fullheart.png");
            }
            is = getClass().getResourceAsStream("/blankheart.png");
            if (is != null) {
                image2 = ImageIO.read(Objects.requireNonNull(is));
            } else {
                System.err.println("Resource not found: /player/blankheart.png");
            }
        }catch (IOException e) {
            System.err.println("Error reading heart image: " + e.getMessage());
        }
    }
}

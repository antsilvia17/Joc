
// Clasa Cage_Object definește un obiect specific "Cage" (cușcă) în joc, cu o imagine asociată și posibilitatea de a avea coliziuni. Este utilizată pentru a crea și manipula obiecte de acest tip în cadrul jocului

package object;

import javax.imageio.ImageIO;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;

public class Cage_Object extends NObject{
    public Cage_Object(){
        name = "Cage";
        try{
            InputStream is = getClass().getResourceAsStream("/cage.png");
            if (is != null) {
                image = ImageIO.read(Objects.requireNonNull(is));
            } else {
                System.err.println("Resource not found: /player/cage.png");
            }
        }catch (IOException e) {
            System.err.println("Error reading cage image: " + e.getMessage());
        }
        collision = true;
    }
}

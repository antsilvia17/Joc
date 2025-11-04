
//Clasa Key_Object definește un obiect specific "Key" (cheie) în joc, cu o imagine asociată și posibilitatea de a avea coliziuni. Este utilizată pentru a crea și manipula obiecte de acest tip în cadrul jocului

package object;

import javax.imageio.ImageIO;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;

public class Key_Object extends NObject{
    public Key_Object(){
        name = "Key";
        try{
            InputStream is = getClass().getResourceAsStream("/key.png");
            if (is != null) {
                image = ImageIO.read(Objects.requireNonNull(is));
            } else {
                System.err.println("Resource not found: /player/key.png");
            }
        }catch (IOException e) {
            System.err.println("Error reading key image: " + e.getMessage());
        }
    }
}

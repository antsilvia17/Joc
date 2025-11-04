
//Clasa Mayor_Object definește un obiect specific "Mayor" (primar) în joc, cu o imagine asociată și posibilitatea de a avea coliziuni. Este utilizată pentru a crea și manipula obiecte de acest tip în cadrul jocului

package object;

import javax.imageio.ImageIO;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;

public class Mayor_Object extends NObject {
    public Mayor_Object(){
        name = "Coin";
        try{
            InputStream is = getClass().getResourceAsStream("/mayor.png");
            if (is != null) {
                image = ImageIO.read(Objects.requireNonNull(is));
            } else {
                System.err.println("Resource not found: /player/mayor.png");
            }
        }catch (IOException e) {
            System.err.println("Error reading mayor image: " + e.getMessage());
        }
    }
}

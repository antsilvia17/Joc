
//Clasa Coin_Object definește un obiect specific "Coin" (banuț) în joc, cu o imagine asociată și posibilitatea de a avea coliziuni. Este utilizată pentru a crea și manipula obiecte de acest tip în cadrul jocului

package object;

import javax.imageio.ImageIO;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;

public class Coin_Object extends NObject {

    public Coin_Object(){
        name = "Coin";
        try{
            InputStream is = getClass().getResourceAsStream("/coin.png");
            if (is != null) {
                image = ImageIO.read(Objects.requireNonNull(is));
            } else {
                System.err.println("Resource not found: /player/coin.png");
            }
        }catch (IOException e) {
            System.err.println("Error reading coin image: " + e.getMessage());
        }
    }
}

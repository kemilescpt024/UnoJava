import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;


public class CardTests {
    @Test
    public void randomColour(){
        Card testCard = new Card();
        ArrayList<String> colours = new ArrayList<>(List.of("Red", "Blue", "Green", "Yellow"));
        String testCardColour = testCard.getColour();
        System.out.println("Card colour generated is:\n" + testCardColour);
        assertTrue(colours.contains(testCardColour));
    }
}

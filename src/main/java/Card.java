import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Card {
    private String colour;
    private String value;
    private int copies = 0;

    public Card(String colour, String value, int copies){
        this.colour = colour;
        this.value = value;
    }

    public Card(){
        this.colour = colourGenerator();
    }

    private String colourGenerator(){
        Random rand = new Random();
        ArrayList<String> colours = new ArrayList<>(List.of("Red", "Blue", "Green", "Yellow"));
        int randIndex = rand.nextInt(colours.size());
        return colours.get(randIndex);
    }

    public String getColour() {
        return colour;
    }

    public int getCopies() {
        return copies;
    }

    public String getValue() {
        return value;
    }
}

package acase;

import com.googlecode.lanterna.TextColor;

public class BlockedCase extends Case {
    
    public  BlockedCase(TextColor color, int posX, int posY) {
        super(true, color,posX,posY); // Call to the superclass constructor
    }
}

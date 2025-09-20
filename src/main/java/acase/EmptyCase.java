package acase;

import com.googlecode.lanterna.TextColor;

public class EmptyCase extends Case {
    
    public  EmptyCase(int posX,int posY) {
        super(false, TextColor.ANSI.DEFAULT,posX, posY); // Call to the superclass constructor
    }
}

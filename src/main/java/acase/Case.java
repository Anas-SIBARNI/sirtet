package acase;
import com.googlecode.lanterna.TextColor;


import grid.Grid;

public class Case {


    boolean isUsedByBlock;
    TextColor color;
    private int posX;
    private int posY;

    private boolean isMoved;

    protected Case(boolean isUsedByBlock, TextColor color, int posX, int posY) {
        this.isUsedByBlock = isUsedByBlock;
        this.color = color;
        this.posX = posX;
        this.posY = posY;
    }

    public boolean isUsedByBlock() {
        return isUsedByBlock;
    }
    public void setUsedByBlock(boolean usedByBlock) {
        isUsedByBlock = usedByBlock;
    }

    public TextColor getColor() {
        return color;
    }
    public void setColor(TextColor color) {
        this.color = color;
    }

    public int getPosX() {
        return posX;
    }
    public void setPosX(int posX) {
        this.posX = posX;
    }
    
    public int getPosY() {
        return posY;
    }
    public void setPosY(int posY) {
        this.posY = posY;
    }

    public boolean isMoved() {
        return isMoved;
    }
    public void setMoved(boolean moved) {
        isMoved = moved;
    }

    public static void addCase(Grid g, Case c){
        g.getGrid()[c.getPosX()][c.getPosY()] = c;
    }

    public String toString(){
        return this.color+"("+this.posX+","+this.posY+")"+ (this.isUsedByBlock ? "*" : " ");
    }
}

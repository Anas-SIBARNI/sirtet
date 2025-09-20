import java.util.Random;

import com.googlecode.lanterna.TextColor;

import acase.*;
import grid.Grid;

public class Block {
    private Case[] blockCase;
    private Forme type;// contient la taille de la matrice de l'objet
    private boolean isActive;
    private final static TextColor[] COLOR = new TextColor[]{
        TextColor.ANSI.RED,
        TextColor.ANSI.GREEN,
        TextColor.ANSI.BLUE,
        TextColor.ANSI.CYAN,
        TextColor.ANSI.MAGENTA,
        TextColor.ANSI.YELLOW,
        TextColor.ANSI.WHITE
    };

    public Block(Forme type, Case[] cases) {
        this.blockCase = new Case[type.getTaille()];
        if (cases.length == type.getTaille()) {
            this.blockCase = cases;
        } else {
            System.out.println("Erreur : le nombre de case ne correspond pas a la taille de la forme");
        }
        this.type = type;
        positionCase(TextColor.ANSI.DEFAULT);
    }

    public Block(Forme type) {
        TextColor blockColor = randomColor();
        Case[] tmp = new Case[type.getTaille()];
        for (int cpt = 0; cpt < type.getTaille(); cpt += 1) {
            tmp[cpt] = new BlockedCase(randomColor(), cpt, cpt);
        }
        this.type = type;
        this.blockCase = tmp;
        positionCase(blockColor);
    }

    private void positionCase(TextColor blockColor) {
        int idx = 0;
        try {
            for (int i = 0; i < this.type.getFormeType().length; i += 1) {
                for (int j = 0; j < this.type.getFormeType()[i].length; j += 1) {
                    if (this.type.getFormeType()[i][j] == 'X' || this.type.getFormeType()[i][j] == 'O') {
                        this.blockCase[idx].setPosX(0 + j);
                        this.blockCase[idx].setPosY(5 - (this.type.getTaille() / 2) + i);
                        this.blockCase[idx].setColor(blockColor);
                        idx += 1;
                    }
                }
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("la forme est incorrect");
        }
    }

    private TextColor randomColor() {
        Random rand = new Random();
        return COLOR[rand.nextInt(COLOR.length)];
    }

    public Case[] getBlockCase() {
        return this.blockCase;
    }

    public Forme getType() {
        return this.type;
    }

    public Case getCase(int id) {
        return this.blockCase[id];
    }

    public boolean getIsActive() {
        return this.isActive;
    }

    public void setX(int x, int id) {
        this.blockCase[id].setPosX(x);
    }

    public void setY(int y, int id) {
        this.blockCase[id].setPosY(y);
    }

    public void setIsActive(boolean b) {
        this.isActive = b;
    }

    public void moveDown(Grid g) {
        Case[][] grid = g.getGrid();
        Case tmp;
        effaceBloc(grid);

        if (moveDownPossible(grid)) {
            for (int i = 0; i < this.blockCase.length; i++) {
                tmp = this.blockCase[i];

                tmp.setPosX(tmp.getPosX() + 1);
                Case.addCase(g, tmp);
            }
        } else {
            for (int i = 0; i < this.blockCase.length; i++) {
                Case.addCase(g, this.blockCase[i]);
            }
        }
        g.setGrid(grid);
    }

    public boolean moveDownPossible(Grid grid) {
        return moveDownPossible(grid.getGrid());
    }

    private boolean moveDownPossible(Case[][] grid) {
    for (Case tmp : this.blockCase) {
        int nextX = tmp.getPosX() + 1;
        int y = tmp.getPosY();

        // Test hors de la grille
        if (nextX >= grid.length) {
            return false;
        }

        // Test collision (sauf avec soi-même !)
        if (!(grid[nextX][y] instanceof EmptyCase) 
            && !belongsToBlock(nextX, y)) {
            return false;
        }
    }
    return true;
}

private boolean belongsToBlock(int x, int y) {
    for (Case c : this.blockCase) {
        if (c.getPosX() == x && c.getPosY() == y) {
            return true;
        }
    }
    return false;
}


    private void effaceBloc(Case[][] grid) {
        Case tmp;
        for (int i = 0; i < this.blockCase.length; i += 1) {
            tmp = this.blockCase[i];
            grid[tmp.getPosX()][tmp.getPosY()] = new EmptyCase(tmp.getPosX(), tmp.getPosY());
        }
    }

    private void afficherBloc(Case[][] grid) {
        Case tmp;
        for (int i = 0; i < this.blockCase.length; i += 1) {
            tmp = this.blockCase[i];
            grid[tmp.getPosX()][tmp.getPosY()] = tmp;
        }
    }

    public void instantDrop(Grid g) {
        while (moveDownPossible(g)) {
            moveDown(g);
        }
        this.setIsActive(false);
    }

    public void moveLeft(Grid g) {
        Case[][] grid = g.getGrid();
        Case tmp;
        for (int i = 0; i < this.blockCase.length; i += 1) {
            tmp = this.blockCase[i];
            grid[tmp.getPosX()][tmp.getPosY()] = new EmptyCase(tmp.getPosX(), tmp.getPosY());
        }

        if (moveLeftPossible(grid)) {
            for (int i = 0; i < this.blockCase.length; i++) {
                tmp = this.blockCase[i];
                tmp.setPosY(tmp.getPosY() - 1);
                Case.addCase(g, tmp);
            }
        } else {
            for (int i = 0; i < this.blockCase.length; i++) {
                Case.addCase(g, this.blockCase[i]);
            }
        }
        g.setGrid(grid);
    }

    private boolean moveLeftPossible(Case[][] grid) {
        boolean result = true;
        Case tmp;
        for (int i = 0; i < this.blockCase.length; i += 1) {
            tmp = this.blockCase[i];
            if (tmp.getPosY() - 1 < 0 || grid[tmp.getPosX()][tmp.getPosY() - 1].isUsedByBlock()) {
                result = false;
            }
        }
        return result;
    }

    public void moveRight(Grid g) {
        Case[][] grid = g.getGrid();
        Case tmp;
        for (int i = 0; i < this.blockCase.length; i += 1) {
            tmp = this.blockCase[i];
            grid[tmp.getPosX()][tmp.getPosY()] = new EmptyCase(tmp.getPosX(), tmp.getPosY());
        }

        if (moveRightPossible(grid)) {
            for (int i = 0; i < this.blockCase.length; i++) {
                tmp = this.blockCase[i];
                tmp.setPosY(tmp.getPosY() + 1);
                Case.addCase(g, tmp);
            }
        } else {
            for (int i = 0; i < this.blockCase.length; i++) {
                Case.addCase(g, this.blockCase[i]);
            }
        }
        g.setGrid(grid);
    }

    private boolean moveRightPossible(Case[][] grid) {
        boolean result = true;
        Case tmp;
        for (int i = 0; i < this.blockCase.length; i += 1) {
            tmp = this.blockCase[i];
            if (tmp.getPosY() + 1 >= grid[i].length || grid[tmp.getPosX()][tmp.getPosY() + 1].isUsedByBlock()) {
                result = false;
            }
        }
        return result;
    }

    public void rotate(Grid g) {
        Case[][] grid = g.getGrid();
        Case[][] matrix = matrixGenerator();
        Case tmp;

        for (Case c : blockCase) {
            tmp = c;
            grid[tmp.getPosX()][tmp.getPosY()] = new EmptyCase(tmp.getPosX(), tmp.getPosY());
        }

        if (rotateIsPossible(grid) ) {
            
            // Calculate center of rotation
            Case rotationcenter = findRotationCenter(matrix);

            // Calculate center of rotation
            int centerX = rotationcenter.getPosX();
            int centerY = rotationcenter.getPosY();

            for (Case c : blockCase) {
                tmp = c;

                // Calculate relative position to center
                int relX = tmp.getPosX() - centerX;
                int relY = tmp.getPosY() - centerY;

                // Rotate 90 degrees clockwise: (x,y) -> (-y,x)
                int newX = centerX - relY;
                int newY = centerY + relX;

                tmp.setPosX(newX);
                tmp.setPosY(newY);
                Case.addCase(g, tmp);
            }
        } else {
            for (Case restore : blockCase) {
                Case.addCase(g, restore);
            }
        }
        g.setGrid(grid);
    }

    boolean rotateIsPossible(Case[][] grid) {
        Case[][] matrix = matrixGenerator();
        Case tmp;

        if (!this.type.getIsRotable()) {return false;}

        // Don't rotate if matrix is empty
        if (matrix.length == 0) {return false;}

        // Calculate center of rotation
        Case rotationcenter = findRotationCenter(matrix);
        if (rotationcenter==null) {return false;} //safety check

        int centerX = rotationcenter.getPosX();
        int centerY = rotationcenter.getPosY();

        // For each case in the block
        for (Case c : blockCase) {

            tmp = c;
            // Calculate relative position to center
            int relX = tmp.getPosX() - centerX;
            int relY = tmp.getPosY() - centerY;

            // Rotate 90 degrees clockwise: (x,y) -> (-y,x)
            int newX = centerX - relY;
            int newY = centerY + relX;

            // Check if new position is valid
            if (!(newX >= 0 && newX < grid.length &&
                    newY >= 0 && newY < grid[0].length &&
                    (grid[newX][newY] instanceof EmptyCase))) {
                return false;
            }
        }
        return true;
    }

    private Case findRotationCenter(Case[][] matrix) {
        // Prefer the 'O' cell if present, otherwise first non-null cell
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (matrix[i][j] != null && this.type.getFormeType()[i][j] == 'O') {
                    return matrix[i][j];
                }
            }
        }
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (matrix[i][j] != null) return matrix[i][j];
            }
        }
        return null; // matrix is empty or inconsistent
    }

    public Case[][] matrixGenerator() {
        char[][] formeType = this.type.getFormeType();
        int n = formeType.length;
        Case[][] matrix = new Case[n][n];
        int k = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if ((formeType[i][j] == 'X' || formeType[i][j] == 'O') && k < this.blockCase.length) {
                    matrix[i][j] = this.blockCase[k];
                    k++;
                } else {
                    matrix[i][j] = null;
                }
            }
        }
        return matrix;
    }

    public boolean canMoveDown(Grid g) { // useless now
        Case[][] grid = g.getGrid();
        int gridWidth = grid.length;
        for (Case c : this.blockCase) {
            int nextX = c.getPosX() + 1;
            int y = c.getPosY();
            // Check if at the bottom
            if (nextX >= gridWidth) {
                return false;
            }
            // Check if the cell below is occupied by a non-block part
            if (grid[nextX][y] != null && !grid[nextX][y].isUsedByBlock() && !(grid[nextX][y] instanceof EmptyCase)) {
                return false;
            }
        }
        return true;
    }

    public boolean canMove(Grid g, int dx, int dy) {
        Case[][] grid = g.getGrid();
        int gridWidth = grid.length;
        int gridHeight = grid[0].length;
        for (Case c : this.blockCase) {
            int newX = c.getPosX() + dx;
            int newY = c.getPosY() + dy;
            // Check bounds
            if (newX < 0 || newX >= gridWidth || newY < 0 || newY >= gridHeight) {
                return false;
            }
            // Check if the cell is occupied by something other than this block
            Case target = grid[newX][newY];
            if ((target instanceof Case) && !(target instanceof EmptyCase)) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        return this.type.toString();
    }

}

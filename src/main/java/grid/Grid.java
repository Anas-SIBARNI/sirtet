package grid;

import acase.*;

public class Grid {
    public final static int WIDTH = 20;
    public final static int HEIGHT = 10;
    private Case[][] grid;

    public Grid(){
        this.grid = new Case[WIDTH][HEIGHT];
        initGrid();
    }
    public Grid(int width, int height){
        this.grid = new Case[width][height];
        initGrid();
    }

       public int countFilledInLine(int y) {
        int count = 0;
        for (int x = 0; x < grid[y].length; x++) {
            if (!(grid[y][x] instanceof EmptyCase)) {
                count++;
            }
        }
        return count;
    }

    private void initGrid(){
        
        for (int i = 0 ; i < grid.length ; i += 1){
            for (int j = 0 ; j < grid[i].length ; j += 1){
                this.grid[i][j] = new EmptyCase(i,j);
            }
        }
    }

    public void reloadGrid(){
        for (int i = 0 ; i < grid.length ; i += 1){
            for (int j = 0 ; j < grid[i].length ; j += 1){
                if (!this.grid[i][j].isUsedByBlock() || (this.grid[i][j].getPosX()!=i || this.grid[i][j].getPosY()!=j)){
                    this.grid[i][j] = new EmptyCase(i,j);
                    Case.addCase(this, this.grid[i][j]);
                }
            }
        }
    }
    public boolean lineCompleted(int y){
        for (int x = 0; x < HEIGHT; x++) { // Parcours des colonnes
            if (grid[y][x] instanceof EmptyCase) {
                return false;
            }
        }
        return true;
    }

    public boolean columnCompleted(int x){
        for (int y = 0; y < WIDTH; y++) { // Parcours des lignes
            if (grid[y][x] instanceof EmptyCase) {
                return false;
            }
        }
        return true;
    }
    public void clearLine(int y) {
        // Décale toutes les lignes au-dessus vers le bas
        for (int row = y; row > 0; row--) {
            for (int col = 0; col < HEIGHT; col++) {
                this.grid[row][col] = this.grid[row-1][col];
                this.grid[row][col].setPosX(row);
                this.grid[row][col].setPosY(col);
            }
        }
        // Remplit la première ligne avec des cases vides
        for (int col = 0; col < HEIGHT; col++) {
            this.grid[0][col] = new EmptyCase(0, col);
        }
    }

    public void clearColumn(int x) {
        // Décale toutes les colonnes à gauche
        for (int col = x; col > 0; col--) {
            for (int row = 0; row < WIDTH; row++) {
                this.grid[row][col] = this.grid[row][col-1];
                this.grid[row][col].setPosX(row);
                this.grid[row][col].setPosY(col);
            }
        }
        // Remplit la première colonne avec des cases vides
        for (int row = 0; row < WIDTH; row++) {
            this.grid[row][0] = new EmptyCase(row, 0);
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        int rows = grid.length;        // = WIDTH (20)
        int cols = grid[0].length;     // = HEIGHT (10)

        // Ligne du haut
        sb.append('┌');
        for (int c = 0; c < cols; c++) {
            sb.append("──");
            sb.append(c < cols - 1 ? '┬' : '┐');
        }
        sb.append('\n');

        // Lignes de contenu
        for (int r = 0; r < rows; r++) {
            sb.append('│');
            for (int c = 0; c < cols; c++) {
                sb.append(grid[r][c].getColor());
                sb.append('│');
            }
            sb.append('\n');

            // Séparateur intermédiaire
            if (r < rows - 1) {
                sb.append('├');
                for (int c = 0; c < cols; c++) {
                    sb.append("──");
                    sb.append(c < cols - 1 ? '┼' : '┤');
                }
                sb.append('\n');
            }
        }

        // Ligne du bas
        sb.append('└');
        for (int c = 0; c < cols; c++) {
            sb.append("──");
            sb.append(c < cols - 1 ? '┴' : '┘');
        }
        sb.append('\n');

        return sb.toString();
    }


    public Case[][] getGrid() {
        return grid;
    }
    public void setGrid(Case[][] grid) {
        this.grid = grid;
    }

    
}

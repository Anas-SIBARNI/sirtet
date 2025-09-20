import com.googlecode.lanterna.graphics.TextGraphics;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.screen.Screen;

import acase.Case;
import acase.EmptyCase;
import grid.Grid;

public class Renderer {
    // constantes layout
    private static final int CELL_W = 2;   // largeur visuelle d'une case
    private static final int PAD = 2;      // marge intérieure du cadre terminal

    public TextGraphics render(Screen screen, Grid grid, String difficulte,
                       String timerStr, int score, int level,Block nextBlock) throws Exception {
        
        TextGraphics tg = screen.newTextGraphics();

        int termCols = screen.getTerminalSize().getColumns();
        int termRows = screen.getTerminalSize().getRows();

        // 1) Cadre terminal (FRAME)
        drawBox(tg, 0, 0, termCols - 1, termRows - 1);
        
        // 2) Header centré
        String[] S = new String[]{
        "           .--.--.   ",
        "          /  /    '. ",
        "         |  :  /`. / ",
        "         ;  |  |--`  ",
        "         |  :  ;_    ",
        "          \\  \\    `. ",
        "           `----.   \\",
        "           __ \\  \\  |",
        "          /  /`--'  /",
        "         '--'.     / ",
        "           `--'---'  ",
        "                     "
        };
        String[] I = new String[]{
            "        ",
            "        ",
            "   ,---,",
            ",`--.' |",
            "|   :  :",
            ":   |  '",
            "|   :  |",
            "'   '  ;",
            "|   |  |",
            "'   :  ;",
            "|   |  '",
            "'   :  |",
            ";   |.' ",
            "'---'   ",
            "        ",
            "        "
        };
        String[] R = new String[]{
            "           ",
            "           ",
            ",-.----.   ",
            "\\    /  \\",
            ";   :    \\",
            "|   | .\\ :",
            ".   : |: |",
            "|   |  \\ :",
            "|   : .  / ",
            ";   | |  \\",
            "|   | ;\\  \\",
            ":   ' | \\.\"",
            ":   : :-'  ",
            "|   |.'    ",
            "`---'      ",
            "           "
     };
     String[] T = new String[]{
            "           ",
            "           ",
            "    ___    ",
            "  ,--.'|_  ",
            "  |  | :,' ",
            "  :  : ' : ",
            ".;__,'  /  ",
            "|  |   |   ",
            ":__,'| :   ",
            "  '  : |__ ",
            "  |  | '.'|",
            "  ;  :    ;",
            "  |  ,   / ",
            "   ---`-'  ",
            "           ",
            "           "
    };
    String[] E = new String[]{
        "   ,---,. ",
        " ,'  .' | ",
        ",---.'   |",
        "|   |   .'",
        ":   :  |-,",
        ":   |  ;/|",
        "|   :   .'",
        "|   |  |-,",
        "'   :  ;/|",
        "|   |    \\",
        "|   :   .'",
        "|   | ,'  ",
        "`----'    ",
        "          "
    };

        // Calcul de la largeur totale du header
        int headerWidth =
            S[0].length() +
            I[0].length() +
            R[0].length() +
            T[0].length() +
            E[0].length() +
            T[0].length() ;

        int headerStartX = (termCols - headerWidth-10) / 2;
        int headerY = 2;

        // Affichage centré et espacé
        int x = headerStartX;
        tg.setForegroundColor(TextColor.ANSI.MAGENTA);
        for (int i = 0; i < S.length; i++) tg.putString(x, headerY + i, S[i]);
        x += S[0].length();

        tg.setForegroundColor(TextColor.ANSI.BLUE_BRIGHT);
        for (int i = 0; i < I.length; i++) tg.putString(x, headerY + i, I[i]);
        x += I[0].length();

        tg.setForegroundColor(TextColor.ANSI.GREEN_BRIGHT);
        for (int i = 0; i < R.length; i++) tg.putString(x, headerY + i, R[i]);
        x += R[0].length();

        tg.setForegroundColor(TextColor.ANSI.YELLOW_BRIGHT);
        for (int i = 0; i < T.length; i++) tg.putString(x, headerY + i, T[i]);
        x += T[0].length();

        tg.setForegroundColor(new TextColor.RGB(255, 140, 0));
        for (int i = 0; i < E.length; i++) tg.putString(x, headerY + i, E[i]);
        x += E[0].length();

        tg.setForegroundColor(TextColor.ANSI.RED_BRIGHT);
        for (int i = 0; i < T.length; i++) tg.putString(x, headerY + i, T[i]);
        tg.setForegroundColor(TextColor.ANSI.DEFAULT); 

        // 3) Infos gauche / droite
        tg.putString(PAD + 1, 3, "Difficulté : " + difficulte);
        String[] right = new String[]{
            "Timer : " + timerStr,
            "Score : " + score,
            "Level : " + level
        };
        int rx = termCols - PAD - 1 - longest(right);
        tg.putString(rx, 3, right[0]);
        tg.putString(rx, 5, right[1]);
        tg.putString(rx, 7, right[2]);

        // 4) Playfield (cadre + grille)
        int rows = grid.getGrid().length;      // = Grid.WIDTH (lignes)
        int cols = grid.getGrid()[0].length;   // = Grid.HEIGHT (colonnes)
        int pfW = cols * CELL_W + 2;           // +2 pour bordures
        int pfH = rows + 2;

        int pfX = (termCols - pfW) / 2;
        int pfY = (termRows - pfH) / 2 + 6;    // +6 pour descendre sous le header

        drawBox(tg, pfX, pfY, pfX + pfW - 1, pfY + pfH - 1);

        // Cadre de preview à gauche de la grille
        tg.putString(pfX-28,pfY-1,"Next Block :");
        drawBox(tg, pfX-30, pfY, pfX - 16, pfY + 7);
        for (int y = pfY + 1; y < pfY + 7; y++) {
            for (int z = pfX - 30 + 1; z < pfX-17; z++) {
            tg.putString(z, y, " ");
            }
        }
        // Affiche le bloc de preview centré dans le cadre
        if (nextBlock != null) {
            for (Case case1 : nextBlock.getBlockCase()) {
                int bx = pfX - 30 + 2 + case1.getPosY() * CELL_W;
                int by = pfY + 2 + case1.getPosX();
                tg.setForegroundColor(case1.getColor());
                tg.putString(bx-2, by, "▣");
            }
            tg.setForegroundColor(TextColor.ANSI.DEFAULT);
        }

        for (int c = 1; c < cols; c += 2) {
            for (int r = 0; r < rows; r++) {
                tg.putString(pfX + 1 + c * CELL_W, pfY + 1 + r, "│");
            }
        }
        
        // 5) Tuiles (simples : vides="  ", pleines="▣")
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                Case cell = grid.getGrid()[r][c];
                if (cell instanceof EmptyCase) {
                    tg.setForegroundColor(TextColor.ANSI.DEFAULT);
                    tg.putString(pfX + 1 + c * CELL_W, pfY + 1 + r, "  ");
                } else {
                    tg.setForegroundColor(cell.getColor());
                    tg.putString(pfX + 1 + c * CELL_W, pfY + 1 + r, "▣");
                }
            }
        }
        tg.setForegroundColor(TextColor.ANSI.DEFAULT);
        screen.refresh();
        return tg;

        }

    private void drawBox(TextGraphics tg, int x1, int y1, int x2, int y2) {
        // coins
        tg.putString(x1, y1, "┌"); tg.putString(x2, y1, "┐");
        tg.putString(x1, y2, "└"); tg.putString(x2, y2, "┘");
        // horizontales
        for (int x = x1 + 1; x < x2; x++) { tg.putString(x, y1, "─"); tg.putString(x, y2, "─"); }
        // verticales
        for (int y = y1 + 1; y < y2; y++) { tg.putString(x1, y, "│"); tg.putString(x2, y, "│"); }
    }

    private int longest(String[] arr) {
        int m = 0; for (String s : arr) m = Math.max(m, s.length()); return m;
    }
    
}

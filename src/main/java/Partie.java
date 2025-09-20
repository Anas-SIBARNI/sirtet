import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;

import acase.Case;
import grid.Grid;
import score.Score;
import score.User;


public class Partie {
    private boolean running = false;
    private boolean paused  = false;
    public int score = 0;
    //private int level = 0;
    public int numeroDePartie;
    //public Sirtet partieEnCours = new Sirtet();

    public long dropDelay = 1000; // 1 sec

    public String[] listeDifficultes = new String[]{"Facile", "Intermédiaire", "Difficile", "Extrême"};
    public long[] intDifficultes = new long[]{1000, 750, 500, 250};

    public Map<String, Long> mapDifficultes = new HashMap<>();

    // Constructors
    public Partie() {
        initDifficultes();
    }
    public Partie(int n) {
        this.numeroDePartie = n;
        initDifficultes();
    }

    public long getDropDelay() {
        return dropDelay;
    }

    private void initDifficultes() {
        for (int i = 0; i < listeDifficultes.length; i++) {
            mapDifficultes.put(listeDifficultes[i], intDifficultes[i]);
        }
    }

    public void applyDifficulty(int choice){
        if (choice < 1 || choice > listeDifficultes.length) {
            throw new IllegalArgumentException("Choix invalide : " + choice);
        }
        String diff = listeDifficultes[choice - 1];
        this.dropDelay = mapDifficultes.get(diff);
    }

    public int askDifficulty() {
        String choix = "";
        int num = 0;
        boolean ok = false;

        while (!ok) {
            try {
                System.out.println("Choisissez la difficulté :");
                for (int i = 0; i < listeDifficultes.length; i++) {
                    System.out.println((i + 1) + " - " + listeDifficultes[i]);
                }
                System.out.print("Votre choix (1-4) : ");

                InputStreamReader isr = new InputStreamReader(System.in);
                BufferedReader br = new BufferedReader(isr);

                choix = br.readLine();
                if (choix.equals("1") || choix.equals("2") || choix.equals("3") || choix.equals("4")) {
                    num = Integer.parseInt(choix);
                    ok = true;
                } else {
                    System.out.println("Choix incorrect, veuillez retaper.\n");
                }

            } catch (IOException ioe) {
                System.out.println("Une erreur est survenue.");
            }
        }

        return num;
    }


    public void start(User j) throws Exception {
        Main.clearScreen();
        int diffChoice = this.askDifficulty();
        this.applyDifficulty(diffChoice);
        String difficulteLabel = this.listeDifficultes[diffChoice - 1];
        Score score = new Score();
        Screen screen = new DefaultTerminalFactory().createScreen();
        screen.startScreen();

        Grid g = new Grid();
        Renderer renderer = new Renderer();
        long startTime = System.currentTimeMillis();
        
        Random rand = new Random();
        Forme[] formes = Forme.values();
        Block currentBlock = new Block(formes[rand.nextInt(formes.length)]);
        Block nextBlock = new Block(formes[rand.nextInt(formes.length)]);

        TextGraphics tg = null;
        boolean gameOver = false;
        int nombreBlocs = 0;
        
        while (!gameOver) {
            currentBlock.setIsActive(true);
            for (Case c : currentBlock.getBlockCase()){
                Case.addCase(g, c);
            }

            long lastDownTime = System.currentTimeMillis();

            while (currentBlock.getIsActive() && !gameOver) {
                 if(diffChoice < 4 && nombreBlocs == 10){
                    nombreBlocs = 0;
                    diffChoice += 1;
                    this.applyDifficulty(diffChoice);
                }
                long now = System.currentTimeMillis();
                String timerStr = String.format("%.2fs", (now - startTime) / 1000.0);

                if(!currentBlock.moveDownPossible(g)){
                    j.ptsLigne(true);
                    nombreBlocs += 1;
                    break;
                }
                if (now - lastDownTime >= this.getDropDelay()) {
                    currentBlock.moveDown(g);
                    lastDownTime = now;
                    g.reloadGrid();
                }

                KeyStroke key = screen.pollInput();
                if (key != null && !paused) {
                    if (key.getKeyType() == KeyType.ArrowLeft) {
                        currentBlock.moveLeft(g);
                    } else if (key.getKeyType() == KeyType.ArrowRight) {
                        currentBlock.moveRight(g);
                    } else if (key.getKeyType() == KeyType.ArrowUp) {
                        currentBlock.rotate(g);
                    } else if (key.getKeyType() == KeyType.ArrowDown) {
                        currentBlock.moveDown(g);
                    }else if (key.getKeyType() == KeyType.Character && key.getCharacter() == ' ') {
                        currentBlock.instantDrop(g);
                    }else if (key.getKeyType() == KeyType.Escape) {
                        this.pause();
                    }
                    
                    g.reloadGrid();
                }
                while (paused) {
                    try { Thread.sleep(100); } catch (InterruptedException e) { e.printStackTrace(); }
                    key = screen.pollInput();
                    if (key != null) {
                        if (key.getKeyType() == KeyType.Character && key.getCharacter() == 'r') {
                            this.resume();
                        }
                    }
                    
                    g.reloadGrid();


                }

                
                tg = renderer.render(screen, g, difficulteLabel, timerStr, j.getPts(), this.getLevel(), nextBlock);

                try { Thread.sleep(16); } catch (InterruptedException e) { e.printStackTrace(); }
                
            }
            for (int y = 0; y < Grid.WIDTH; y++) {
                if (g.lineCompleted(y)) g.clearLine(y);
            }
            for (int x = 0; x < Grid.HEIGHT; x++) {
                if (g.columnCompleted(x)) g.clearColumn(x);
            }
            
             if (g.countFilledInLine(0) >0 && !g.lineCompleted(0)) {
                gameOver = true;
            }

            currentBlock=nextBlock;
            nextBlock = new Block(formes[rand.nextInt(formes.length)]);

        }
        
        // Fin de partie :
        //score.save(j.getName(), j.getPts());
        this.finDePartie(screen, j);
        
        }   
        
    

    public void stop()  { running = false; }
    public void pause() { paused = true; }
    public void resume() { paused = false; }
    //public void setLevel(int lvl) { level = lvl; }


    public static String center(String text){
        String resultat = "";
        int tailleLigne = 190;

        resultat += "    ";
        for(int i=0; i<(tailleLigne - text.length() - 8)/2; i++){
            resultat += " ";
        }
        resultat += text;
        if(text.length()%2!=0){
            resultat += " ";
        }
        for(int i=0; i<(tailleLigne - text.length() - 8)/2; i++){
            resultat += " ";
        }
        resultat += "    ";

        return resultat;
    }

    public int getLevel(){
        // TODO
        return 1;
    }

    public String demanderUsername(){
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        while (true) {
            System.out.print("Entrez votre pseudo: ");
            try {
                String nom = br.readLine();
                if (nom != null) {
                    nom = nom.trim();
                    if (!nom.isEmpty()) return nom;
                }
                System.out.println("Le pseudo ne peut pas être vide.");
            } catch (IOException e) {
                System.out.println("Erreur de lecture, réessayez.");
            }
        }
    }

    private void finDePartie(Screen screen, User j) throws IOException {
    screen.clear();
    TextGraphics tg = screen.newTextGraphics();
    tg.setForegroundColor(TextColor.ANSI.WHITE);
    tg.putString(2, 2, "=====================================");
    tg.putString(2, 3, "            FIN DE PARTIE            ");
    tg.putString(2, 4, "=====================================");
    tg.putString(2, 6, "Score : " + j.getPts());
    tg.putString(2, 8, "Tapez votre pseudo puis Entrée :");
    tg.putString(2,10, "> ");
    screen.refresh();

    // saisie pseudo via Lanterna
    StringBuilder pseudo = new StringBuilder();
    int x = 4, y = 10;
    while (true) {
        KeyStroke k = screen.readInput(); // bloquant
        if (k == null) continue;
        if (k.getKeyType() == KeyType.Enter) break;
        if (k.getKeyType() == KeyType.Escape) { pseudo.setLength(0); break; }
        if (k.getKeyType() == KeyType.Backspace) {
            if (pseudo.length() > 0) {
                pseudo.setLength(pseudo.length() - 1);
                tg.putString(x + pseudo.length(), y, " ");
                screen.refresh();
            }
            continue;
        }
        if (k.getKeyType() == KeyType.Character && k.getCharacter() != null) {
            pseudo.append(k.getCharacter());
            tg.putString(x + pseudo.length() - 1, y, String.valueOf(k.getCharacter()));
            screen.refresh();
        }
    }
    String nom = pseudo.toString().trim();
    if (nom.isEmpty()) nom = j.getName();

    // sauvegarde UNE fois
    Score s = new Score();
    s.save(nom, j.getPts());

    // message + ATTENTE d'Entrée avant de quitter
    tg.putString(2, 12, "Score sauvegardé. Appuyez sur Entrée pour revenir au menu...");
    screen.refresh();
   
    // fermer proprement le Screen avant d’écrire en console
    screen.stopScreen();
    Main.clearScreen();
    Main.retourMenu();
}

    
}

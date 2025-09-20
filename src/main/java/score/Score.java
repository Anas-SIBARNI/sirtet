package score;

import java.util.ArrayList;
import java.util.List;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.io.BufferedReader;
import java.io.BufferedWriter;

public class Score {
    private ArrayList<String> users;
    private ArrayList<String> scores;

    public Score() throws IOException{
        this.scores = new ArrayList<String>();
        this.users = new ArrayList<String>();
        initScore();
    }
    public void initScore() throws IOException{
        this.add("scores.csv");
    }

    public boolean add(String filename) throws IOException {
    FileReader fr = new FileReader(chemin(filename).toString());
    BufferedReader br = new BufferedReader(fr);
    String line;
    while ((line = br.readLine()) != null) {
        users.add(getUser(line));
        scores.add(getScore(line));
    }
    br.close();
    return true;
}

public String getUser(String line) {
    int i = 0;
    while (line.charAt(i) != ':') {
        i++;
    }
    return line.substring(0, i);
}

public String getScore(String line) {
    int i = 0;
    while (line.charAt(i) != ':') {
        i++;
    }
    return line.substring(i + 1); // +1 pour ne pas garder le ':'
}

    public String toString() {
        String valeur ="";
        for(int i=0; i<scores.size();i++){
            String ligne = i + ". " + users.get(i) + scores.get(i);
            valeur += center(ligne) + "\n";
        }
        return valeur;
    }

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

    public void save(String name, int score) throws IOException{
        int indexUser = joueurDejaEnregistre(name);
        if(indexUser == -1){
            nouvelleLigneCSV(name, score);
        } else {
            modifierValeurDansCSVJoueurs(indexUser, 1, "" + score);
        }

        trierFichierScoresDesc();
    }


    static int joueurDejaEnregistre(String joueur) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(chemin("scores.csv").toString()))) {
            String ligne;
            int index = 0;
            while ((ligne = br.readLine()) != null) {
                String[] colonnes = ligne.split(":");
                if (colonnes[0].equals(joueur)) {
                    return index; // ligne trouvée
                }
                index++;
            }
        }
        return -1; // non trouvé
    }

    static void nouvelleLigneCSV(String name, int score) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(chemin("scores.csv").toString(), true))) {
            bw.write(name + ":" + score);
            bw.newLine();
        }
    }

    public static void modifierValeurDansCSVJoueurs(int rIndice, int cIndice, String valeur) throws IOException {
        // cIndice = 1 -> colonne Score
        List<String[]> contenu = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(chemin("scores.csv").toString()))) {
            String ligne;
            while ((ligne = br.readLine()) != null) {
                contenu.add(ligne.split(":"));
            }
        }

        if (rIndice < contenu.size() && cIndice < contenu.get(rIndice).length) {
            contenu.get(rIndice)[cIndice] = valeur;
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(chemin("scores.csv").toString()))) {
            for (String[] ligne : contenu) {
                bw.write(String.join(":", ligne));
                bw.newLine();
            }
        }
    }

    public static StringBuilder chemin(String fichiercsv) {
        return new StringBuilder(System.getProperty("user.dir"))
                .append(File.separator).append("res").append(File.separator).append("data").append(File.separator).append(fichiercsv);
    }

    public static void trierFichierScoresDesc() throws IOException {
        Path path = Paths.get(chemin("scores.csv").toString());

        List<String> lignes = Files.readAllLines(path);

        // Bubble sort maison (tri décroissant sur le score)
        for (int i = 0; i < lignes.size() - 1; i++) {
            for (int j = 0; j < lignes.size() - i - 1; j++) {
                int score1 = Integer.parseInt(lignes.get(j).split(":")[1]);
                int score2 = Integer.parseInt(lignes.get(j + 1).split(":")[1]);

                if (score1 < score2) { // inversion si le suivant est plus grand
                    String tmp = lignes.get(j);
                    lignes.set(j, lignes.get(j + 1));
                    lignes.set(j + 1, tmp);
                }
            }
        }

        Files.write(path, lignes);
    }

    public void showScore() {
    int n = Math.min(users.size(), scores.size());
    System.out.println(center("====== SCORES ======"));
    for (int i = 0; i < n; i++) {
        System.out.println(center((i + 1) + ". " + users.get(i) + " : " + scores.get(i)));
    }
}



}

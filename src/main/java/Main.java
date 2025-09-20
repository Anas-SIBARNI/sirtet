import score.Score;
import score.User;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;


public class Main {

    public static void main(String[] args) throws Exception{
        clearScreen();
        boolean arreterProgramme = false;
        boolean choixCorrect = false;
        String choix = "";
        User j = new User("joueur1");
        while(!arreterProgramme){
            choixCorrect = false;
            displayMenu();

            do {
                System.out.print("Entrez votre choix (1, 2, 3 ou 4) : ");
                try{
                    InputStreamReader isr = new InputStreamReader(System.in);
                    BufferedReader br = new BufferedReader(isr);
                    
                    if (choix == null) { // <== cas CTRL+D ou CTRL+Z
                        System.out.println("Choix incorrect");
                        arreterProgramme = true; // ou faire un break
                    break;
        }
                    choix = br.readLine();
                    if(choix.equals("1") || choix.equals("2") || choix.equals("3") || choix.equals("4")){
                        choixCorrect = true;
                    }else{
                        System.out.println("Choix incorrect");
                    }
                } catch (IOException ioe){
                    System.out.println("Une erreur est survenue ");
                    
                }
            } while (!choixCorrect);


            switch (choix) {
                case "1":
                    System.out.println("Lancer une partie...");
                    Partie partie = new Partie();
                    partie.start(j);
                    break;

                case "2":
                    System.out.println("Afficher les scores...");
                    clearScreen();
                    try {
                        Score s = new Score();
                        s.showScore();
                    } catch (IOException e) {
                        System.out.println("Le fichier score.csv n'a pas été trouvé");
                    }
                    retourMenu();
                    break;

                case "3":
                    clearScreen();
                    displayDoc();
                    retourMenu();
                    break;

                case "4":
                    arreterProgramme = true;
                    break;

                default:
                    System.out.println("Choix incorrect");
                    break;
            }

        }
    }

    public static void displayDoc(){
        try( 
            FileReader fileReader = new FileReader("res/documentation.txt"); 
            BufferedReader read = new BufferedReader(fileReader);){
            String line;
            while ((line = read.readLine()) != null) {
                System.out.println(center(line));
            }
            read.close();
        }catch (IOException e){
            System.out.println("Le fichier documentation.txt n'a pas été trouvé");
        }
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

    
    private static void displayMenu(){
        try(
            FileReader fileReader = new FileReader("res/menu.txt"); 
            BufferedReader read = new BufferedReader(fileReader);){
            String line;
            while ((line = read.readLine()) != null) {
                System.out.println(center(line));
            }
            read.close();
        }catch (IOException e){
            System.out.println("le fichier que vous demandez n'existe pas");
            System.out.println("affichage écran d'accueil");
        }

        System.out.println(center("1 - Lancer une partie"));
        System.out.println(center("2 - Afficher les scores"));
        System.out.println(center("3 - Règles"));
        System.out.println(center("4 - Quitter le jeu"));
    }

    public static void clearScreen() {  
        System.out.print("\033[H\033[2J");

    }

   

    public static void retourMenu() {
        System.out.println("Appuyez sur Entrée pour revenir au menu principal...");
        try {
            System.in.read();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
}

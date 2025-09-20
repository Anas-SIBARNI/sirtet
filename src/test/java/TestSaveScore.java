import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import java.io.FileReader;
import java.io.FileNotFoundException;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestSaveScore {
    
    @BeforeEach
    public void setUp() {
        SaveScore saveScore = new SaveScore(100, "testUser");
    }

    @Test
    public void testChemin() {
        SaveScore saveScore = new SaveScore(100, "testUser");
        StringBuilder expectedPath = new StringBuilder(System.getProperty("user.dir"))
                .append(java.io.File.separator).append("src").append(java.io.File.separator).append("main").append(java.io.File.separator)
                .append("data").append(java.io.File.separator).append("scores.csv");
        assertEquals(expectedPath.toString(), saveScore.chemin("scores.csv").toString());
    }

    @Test
    public void testSave() {
        SaveScore saveScore = new SaveScore(150, "unitTestUser");
        saveScore.save("test_scores.csv");
        java.io.File file = new java.io.File(saveScore.chemin("test_scores.csv").toString());
        assertTrue(file.exists());
        file.delete(); // Clean up after test
    }
    
    @Test
    public void testCorrectlySavedContent() throws FileNotFoundException {
        SaveScore saveScore = new SaveScore(250, "contentTestUser");
        saveScore.save("test_scores_content.csv");
        java.io.File file = new java.io.File(saveScore.chemin("test_scores_content.csv").toString());
        assertTrue(file.exists());
        FileReader fr = new FileReader(file);
        char[] content = new char[(int) file.length()];
        try {fr.read(content);
        } catch (Exception e) {}
        String fileContent = new String(content);
        assertEquals("contentTestUser:250", fileContent);
        file.delete(); // Clean up after test
    }

    @Test
    public void testNoSameUser() {
        SaveScore saveScore = new SaveScore(300, "uniqueUser");
        assertTrue(saveScore.noSameUser("test_unique_user.csv"));
        saveScore.save("test_unique_user.csv");
        assertTrue(!saveScore.noSameUser("test_unique_user.csv"));
        java.io.File file = new java.io.File(saveScore.chemin("test_unique_user.csv").toString());
        file.delete(); // Clean up after test
    }

    @Test
    public void testSortCsvByScore() {
        SaveScore saveScore = new SaveScore(0, "dummy");
        saveScore.save("test_sort_scores.csv");
        saveScore = new SaveScore(200, "highScoreUser");
        saveScore.save("test_sort_scores.csv");
        saveScore = new SaveScore(100, "midScoreUser");
        saveScore.save("test_sort_scores.csv");
        saveScore.sortCsvByScore("test_sort_scores.csv");
        java.io.File file = new java.io.File(saveScore.chemin("test_sort_scores.csv").toString());
        assertTrue(file.exists());
        try (java.io.BufferedReader br = new java.io.BufferedReader(new FileReader(file))) {
            String firstLine = br.readLine();
            assertEquals("highScoreUser:200", firstLine);
            String secondLine = br.readLine();
            assertEquals("midScoreUser:100", secondLine);
            String thirdLine = br.readLine();
            assertEquals("dummy:0", thirdLine);
        } catch (Exception e) {
            e.printStackTrace();
        }
        file.delete(); // Clean up after test
    }
}

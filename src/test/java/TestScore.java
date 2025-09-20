

import org.junit.Test;
import static org.junit.Assert.*;
import score.Score;
import java.io.IOException;

public class TestScore {
    @Test
    public void testGetUser() {
        Score score = new Score();
        String line = "Alice:100";
        assertEquals("Alice", score.getUser(line));
    }

    @Test
    public void testGetScore() {
        Score score = new Score();
        String line = "Alice:100";
        assertEquals(":100", score.getScore(line));
    }

    @Test
    public void testAdd() throws IOException {
        Score score = new Score();
        boolean result = score.add("score.csv");
        assertTrue(result);
    }
}

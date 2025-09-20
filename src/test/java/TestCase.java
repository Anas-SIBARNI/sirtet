import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import acase.*;

public class TestCase {

    void testIsUsedByBlock() {
        Case cEmpty =new EmptyCase();
        assertFalse(cEmpty.isUsedByBlock());
        assertEquals(cEmpty.getColor(), "ANSI_BLACK");

        Case cUsed =new BlockedCase("ANSI_WHITE");
        assertTrue(cUsed.isUsedByBlock());
        assertEquals(cUsed, "ANSI_WHITE");
    }
}

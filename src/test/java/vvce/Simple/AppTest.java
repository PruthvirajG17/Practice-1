
package vvce.Simple;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class AppTest {

    App app = new App();

    @Test
    public void testAdd() {
        assertEquals(11, app.add(5, 6));
    }

    @Test
    public void testSub() {
        assertEquals(-1, app.sub(5, 6));
    }

    @Test
    public void testIsPositive() {
        assertTrue(app.isPositive(5));
        assertFalse(app.isPositive(-5));
        assertFalse(app.isPositive(0));
    }
}


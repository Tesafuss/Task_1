package praktikum;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class BunTest {
    private static final String BUN_TYPE = "Супер Сырная";
    private static final float PRICE = 49.9f;

    private Bun bun;

    @Before
    public void setUp() {
        bun = new Bun(BUN_TYPE, PRICE);
    }

    @Test
    public void getBunNameShouldReturnCorrectName() {
        assertEquals(BUN_TYPE, bun.getName());
    }

    @Test
    public void getBunPriceShouldReturnCorrectPrice() {
        assertEquals(PRICE, bun.getPrice(), 0.0f);
    }
}
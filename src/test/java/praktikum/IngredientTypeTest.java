package praktikum;

import org.junit.Test;

import static org.junit.Assert.assertArrayEquals;

public class IngredientTypeTest {

    @Test
    public void enumShouldContainSauceAndFilling() {
        IngredientType[] expected = {IngredientType.SAUCE, IngredientType.FILLING};
        assertArrayEquals(expected, IngredientType.values());
    }
}
package praktikum;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import static org.junit.Assert.*;

@RunWith(Parameterized.class)
public class IngredientTest {

    private final IngredientType type;
    private final String name;
    private final float price;

    private Ingredient ingredient;

    public IngredientTest(IngredientType type, String name, float price) {
        this.type = type;
        this.name = name;
        this.price = price;
    }

    @Parameterized.Parameters(name = "{index}: type {0}, ingredient {1}, price = {2}")
    public static Object[][] dataForTest() {
        return new Object[][] {
                {IngredientType.SAUCE, "Чипотл", 83.3f},
                {IngredientType.FILLING, "Пармезан", 13.3f}
        };
    }

    @Before
    public void setUp() {
        ingredient = new Ingredient(type, name, price);
    }

    @Test
    public void getPriceShouldReturnExpectedPrice() {
        assertEquals(price, ingredient.getPrice(), 0.0f);
    }

    @Test
    public void getNameShouldReturnExpectedName() {
        assertEquals(name, ingredient.getName());
    }

    @Test
    public void getTypeShouldReturnExpectedType() {
        assertEquals(type, ingredient.getType());
    }
}
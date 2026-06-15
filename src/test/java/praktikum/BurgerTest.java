package praktikum;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.when;

@RunWith(MockitoJUnitRunner.class)
public class BurgerTest {

    private Burger burger;

    private static final String BUN_TYPE = "Ржанная";
    private static final float BUN_PRICE = 14.6f;

    private static final String SAUCE_NAME = "Барбекю";
    private static final IngredientType SAUCE_TYPE = IngredientType.SAUCE;
    private static final float SAUCE_PRICE = 23.3f;

    private static final String FILLING_NAME = "Наггетс";
    private static final IngredientType FILLING_TYPE = IngredientType.FILLING;
    private static final float FILLING_PRICE = 49.5f;
    private static final float TOTAL_PRICE = 2 * BUN_PRICE + SAUCE_PRICE + FILLING_PRICE;

    @Mock
    private Bun bun;

    @Mock
    private Ingredient ingredientSauce;

    @Mock
    private Ingredient ingredientFilling;

    @Before
    public void setUp() {
        burger = new Burger();

        when(bun.getName()).thenReturn(BUN_TYPE);
        when(bun.getPrice()).thenReturn(BUN_PRICE);

        when(ingredientSauce.getType()).thenReturn(SAUCE_TYPE);
        when(ingredientSauce.getName()).thenReturn(SAUCE_NAME);
        when(ingredientSauce.getPrice()).thenReturn(SAUCE_PRICE);

        when(ingredientFilling.getType()).thenReturn(FILLING_TYPE);
        when(ingredientFilling.getName()).thenReturn(FILLING_NAME);
        when(ingredientFilling.getPrice()).thenReturn(FILLING_PRICE);
    }


    @Test
    public void setBunsShouldSetReceivedBun() {
        burger.setBuns(bun);
        assertEquals(bun, burger.bun);
    }

    @Test
    public void addIngredientShouldFillListOfIngredients() {
        burger.addIngredient(ingredientSauce);

        assertTrue(burger.ingredients.contains(ingredientSauce));
        assertEquals(1, burger.ingredients.size());
    }

    @Test
    public void removeIngredientShouldMakeListEmpty() {
        burger.addIngredient(ingredientSauce);
        burger.removeIngredient(0);

        assertTrue(burger.ingredients.isEmpty());
    }

    @Test
    public void moveIngredientShouldChangePositionInList() {
        burger.addIngredient(ingredientSauce);
        burger.addIngredient(ingredientFilling);

        burger.moveIngredient(0, 1);
        assertEquals(1, burger.ingredients.indexOf(ingredientSauce));
        assertEquals(0, burger.ingredients.indexOf(ingredientFilling));
    }

    @Test
    public void getPriceShouldReturnSumOfAll() {

        burger.setBuns(bun);
        burger.addIngredient(ingredientSauce);

        float expected = 2 * BUN_PRICE + SAUCE_PRICE;
        assertEquals(expected, burger.getPrice(), 0.0f);

    }

    @Test
    public void getReceiptShouldReturnCompoundAndSum () {

        burger.setBuns(bun);
        burger.addIngredient(ingredientSauce);
        burger.addIngredient(ingredientFilling);

        String expected = String.format(
                "(==== %s ====)%n" +
                        "= sauce %s =%n" +
                        "= filling %s =%n" +
                        "(==== %s ====)%n%n" +
                        "Price: %f%n",
                bun.getName(),
                ingredientSauce.getName(),
                ingredientFilling.getName(),
                bun.getName(),
                TOTAL_PRICE
        );
        assertEquals(expected, burger.getReceipt());
    }
}
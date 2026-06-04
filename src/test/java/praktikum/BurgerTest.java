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

    private static final String BUNTYPE = "Ржанная";
    private static final float BUNPRICE = 14.6f;

    private static final String SAUCENAME = "Барбекю";
    private static final IngredientType SAUCETYPE = IngredientType.SAUCE;
    private static final float SAUCEPRICE = 23.3f;

    private static final String FILLINGNAME = "Наггетс";
    private static final IngredientType FILLINGTYPE = IngredientType.FILLING;
    private static final float FILLINGPRICE = 49.5f;

    @Mock
    private Bun bun;

    @Mock
    private Ingredient ingredientSauce;

    @Mock
    private Ingredient ingredientFilling;

    @Before
    public void setUp() {
        burger = new Burger();

        when(bun.getName()).thenReturn(BUNTYPE);
        when(bun.getPrice()).thenReturn(BUNPRICE);

        when(ingredientSauce.getType()).thenReturn(SAUCETYPE);
        when(ingredientSauce.getName()).thenReturn(SAUCENAME);
        when(ingredientSauce.getPrice()).thenReturn(SAUCEPRICE);

        when(ingredientFilling.getType()).thenReturn(FILLINGTYPE);
        when(ingredientFilling.getName()).thenReturn(FILLINGNAME);
        when(ingredientFilling.getPrice()).thenReturn(FILLINGPRICE);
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

        float expected = 2 * BUNPRICE + SAUCEPRICE;
        assertEquals(expected, burger.getPrice(), 0.0f);

    }

    @Test
    public void getReceiptShouldReturnCompoundAndSum () {

        burger.setBuns(bun);
        burger.addIngredient(ingredientSauce);
        burger.addIngredient(ingredientFilling);

        String expected = String.format(
                "(==== %s ====)%n" +
                        "= %s %s =%n" +
                        "= %s %s =%n" +
                        "(==== %s ====)%n" +
                        "%nPrice: %f%n",
                bun.getName(),
                ingredientSauce.getType().toString().toLowerCase(),
                ingredientSauce.getName(),
                ingredientFilling.getType().toString().toLowerCase(),
                ingredientFilling.getName(),
                bun.getName(),
                2 * BUNPRICE + SAUCEPRICE + FILLINGPRICE
        );
        assertEquals(expected, burger.getReceipt());
    }
}
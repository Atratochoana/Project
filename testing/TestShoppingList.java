import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestShoppingList {
   private final ShoppingList shoppingList = new ShoppingList();

   
   @Test
	public void currentCount() {
      int expected = shoppingList.getCollected("Test");
      assertEquals(expected,0);
   }

   @Test
   public void toCollect() {
      int expected = shoppingList.getToCollect("Test");
      assertEquals(expected,5);
   }
}
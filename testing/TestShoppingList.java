import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestShoppingList {
   private final ShoppingList shoppingList = new ShoppingList();

   
   @Test
	public void addedItemCount() {
      shoppingList.addItem("Test", 5);
      assertEquals(shoppingList.getCollected("Test"),5);
      shoppingList.removeItem("Test");
   }
}
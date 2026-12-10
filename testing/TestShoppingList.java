import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestShoppingList {
   private final ShoppingList shoppingList = new ShoppingList();

   @Test
	public void currentCount() {
      int actual = shoppingList.getCollected("Test");
      assertEquals(0,actual);
   }

   @Test
   public void toCollect() {
      int actual = shoppingList.getToCollect("Test");
      assertEquals(5,actual);
   }

   @Test
   public void checkUpdatedCount() {
      shoppingList.createItem("TestCollectedUpdate", 5);
      shoppingList.setCollected("TestCollectedUpdate", 3);
      int actual = shoppingList.getCollected("TestCollectedUpdate");
      assertEquals(3,actual);
   }
}
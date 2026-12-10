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
      shoppingList.deleteItem("TestCollectedUpdate");
      assertEquals(3,actual);
   }

   @Test
   public void addAnItem() {
      shoppingList.createItem("Testing123", 2);
      int actual = shoppingList.getToCollect("Testing123");
      shoppingList.deleteItem("Testing123");
      assertEquals(2,actual);
   }

   @Test
   public void deleteItem() {
      shoppingList.createItem("TestToDelete", 0);
      assertEquals(true,shoppingList.deleteItem("TestToDelete"));
   }

}
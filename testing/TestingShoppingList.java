import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class TestingShoppingList {
    @Test
    void canReadShoppingListItems() {
        assertNotNull(ShoppingList.readItems());
    }
}
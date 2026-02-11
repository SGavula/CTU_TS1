import cz.cvut.fel.ts1.shop.EShopController;
import cz.cvut.fel.ts1.shop.ShoppingCart;
import cz.cvut.fel.ts1.shop.StandardItem;
import cz.cvut.fel.ts1.storage.NoItemInStorage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static cz.cvut.fel.ts1.shop.EShopController.getStorage;
import static cz.cvut.fel.ts1.shop.EShopController.purchaseShoppingCart;

public class EShopControllerTest {

    private StandardItem item1;
    private StandardItem item2;
    private ShoppingCart newCart;

    @BeforeEach
    public void initEShop() {
        EShopController.startEShop();

        item1 = new StandardItem(1, "Dancing Panda v.2", 5000, "GADGETS", 5);
        item2 = new StandardItem(2, "Dancing Panda v.3 with USB port", 6000, "GADGETS", 10);

        newCart = new ShoppingCart();
    }

    @Test
    public void purchaseShoppingCart_filledCart_sucessfulPurchase() {
        // Act
        EShopController.getStorage().insertItems(item1, 10);
        EShopController.getStorage().insertItems(item2, 15);
        newCart.addItem(item1);
        newCart.addItem(item2);

        // Assert
        Assertions.assertDoesNotThrow(() -> {
            purchaseShoppingCart(newCart, "Libuse Novakova","Kosmonautu 25, Praha 8");
        });

        Assertions.assertEquals(9, EShopController.getStorage().getItemCount(1));
        Assertions.assertEquals(14, EShopController.getStorage().getItemCount(2));

        Assertions.assertEquals(1, EShopController.getArchive().getHowManyTimesHasBeenItemSold(item1));
        Assertions.assertEquals(1, EShopController.getArchive().getHowManyTimesHasBeenItemSold(item2));
    }

    @Test
    public void purchaseShoppingCart_emptyCart_throwAnExceptionEmptyCart() {
        // Act
        Exception exception = Assertions.assertThrows(Exception.class, () -> {
            purchaseShoppingCart(newCart, "Libuse Novakova","Kosmonautu 25, Praha 8");
        });

        String expectedMessage = "Shopping cart is empty";
        String actualMessage = exception.getMessage();

        // Assert
        Assertions.assertEquals(expectedMessage, actualMessage);

    }

    @Test
    void purchaseShoppingCart_itemAddedRemovedAndReadded_orderProcessedCorrectly() {
        // Act - add new item to the cart
        newCart.addItem(item1);
        // Assert - check if item was added to cart
        Assertions.assertEquals(1, newCart.getItemsCount());

        // Act - remove item from cart
        newCart.removeItem(item1.getID());
        // Assert - check if item was removed from cart
        Assertions.assertEquals(0, newCart.getItemsCount());

        // Act - add new item to the cart
        newCart.addItem(item2);
        // Assert - check if item was added tp cart
        Assertions.assertEquals(1, newCart.getItemsCount());

        // Act - get total price of the cart
        int totalPrice = newCart.getTotalPrice();
        Assertions.assertEquals(item2.getPrice(), totalPrice);
    }

    @Test
    public void storage_itemAddedRemovedAndReadded_orderProcessedCorrectly() throws NoItemInStorage {
        // Act - add items
        EShopController.getStorage().insertItems(item1, 10);
        int item1Count = EShopController.getStorage().getItemCount(item1);
        // Assert - check if item was added to storage with require count
        Assertions.assertEquals(10, item1Count);

        // Act - remove half of the items
        EShopController.getStorage().removeItems(item1, 5);
        int item1CountAfterRemoveItems = EShopController.getStorage().getItemCount(item1);
        // Assert - check if corrent number of item1 was removed from storage
        Assertions.assertEquals(5, item1CountAfterRemoveItems);

        // Act - add another 10 items
        EShopController.getStorage().insertItems(item1, 15);
        int item1CountAfterReadded = EShopController.getStorage().getItemCount(item1);
        // Assert - check if item was readded to storage with require count
        Assertions.assertEquals(20, item1CountAfterReadded);
    }

}

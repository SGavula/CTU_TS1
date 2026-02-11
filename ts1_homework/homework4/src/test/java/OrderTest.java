import cz.cvut.fel.ts1.shop.Order;
import cz.cvut.fel.ts1.shop.ShoppingCart;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class OrderTest {
    private ShoppingCart shoppingCart;
    private String customerName;
    private String customerAddress;
    private int state;

    @BeforeEach
    public void initData() {
        shoppingCart = new ShoppingCart();
        customerName = "John Doe";
        customerAddress = "123 Main St";
        state = 1;
    }

    @Test
    public void constructorWithState_setCorrectParameters_correctParameters() {
        // Act
        Order order = new Order(shoppingCart, customerName, customerAddress, state);

        // Assert
        Assertions.assertEquals(shoppingCart.getCartItems(), order.getItems());
        Assertions.assertEquals(customerName, order.getCustomerName());
        Assertions.assertEquals(customerAddress, order.getCustomerAddress());
        Assertions.assertEquals(state, order.getState());
    }

    @Test
    public void constructorWithState_setShoppingCartToNull_throwsNullPointerException() {
        // Assert
        Assertions.assertThrows(NullPointerException.class, () -> {
            new Order(null, customerName, customerAddress, state);
        });
    }

    @Test
    public void constructorWithoutState_setCorrectParameters_correctParameters() {
        // Act
        Order order = new Order(shoppingCart, customerName, customerAddress);

        // Assert
        Assertions.assertEquals(shoppingCart.getCartItems(), order.getItems());
        Assertions.assertEquals(customerName, order.getCustomerName());
        Assertions.assertEquals(customerAddress, order.getCustomerAddress());
        Assertions.assertEquals(0, order.getState());
    }

    @Test
    public void constructorWithoutState_setShoppingCartToNull_throwsNullPointerException() {
        // Assert
        Assertions.assertThrows(NullPointerException.class, () -> {
            new Order(null, customerName, customerAddress);
        });
    }
}

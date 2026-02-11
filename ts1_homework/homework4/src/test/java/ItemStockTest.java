import cz.cvut.fel.ts1.shop.Item;
import cz.cvut.fel.ts1.shop.StandardItem;
import cz.cvut.fel.ts1.storage.ItemStock;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class ItemStockTest {
    private StandardItem item;
    private ItemStock itemStock;

    @BeforeEach
    public void initData() {
        item = new StandardItem(1, "Playstation 5", 500.0f, "Gaming Console", 5);
        itemStock = new ItemStock(item);
    }

    @Test
    public void constructor_setCorrectParameters_correctParameters() {
        // Assert
        Assertions.assertEquals(item, itemStock.getItem());
        Assertions.assertEquals(0, itemStock.getCount());
    }

    @ParameterizedTest
    @CsvSource({"1, 1", "2, 2", "0, 0", "-1, -1", "-2, -2"})
    public void increaseItemCount_addValue_setCount(int x, int expected) {
        // Act
        itemStock.increaseItemCount(x);

        // Assert
        Assertions.assertEquals(expected, itemStock.getCount());
    }

    @ParameterizedTest
    @CsvSource({"1, -1", "2, -2", "0, 0", "-1, 1", "-2, 2"})
    public void decreaseItemCount_addValue_setCount(int x, int expected) {
        // Act
        itemStock.decreaseItemCount(x);

        // Assert
        Assertions.assertEquals(expected, itemStock.getCount());
    }

}

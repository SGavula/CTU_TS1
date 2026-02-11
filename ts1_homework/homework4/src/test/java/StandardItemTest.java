import cz.cvut.fel.ts1.shop.StandardItem;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;


public class StandardItemTest {

    private StandardItem item;

    @BeforeEach
    public void initItem() {
        item = new StandardItem(1, "Playstation 5", 500.0f, "Gaming Console", 4);
    }

    @Test
    public void constructor_setCorrectParameters_noErrorParametersAreSetCorrectly() {
        // Assert
        Assertions.assertEquals(1, item.getID());
        Assertions.assertEquals("Playstation 5", item.getName());
        Assertions.assertEquals(500.0f, item.getPrice());
        Assertions.assertEquals("Gaming Console", item.getCategory());
        Assertions.assertEquals(4, item.getLoyaltyPoints());
    }

    @Test
    public void copy_copyOriginalStandardItem_standardItem() {
        // Act
        StandardItem copiedItem = item.copy();

        // Assert
        Assertions.assertEquals(item, copiedItem);
    }

    static Object[][] equalsTestData() {
        return new Object[][] {
                {
                    new StandardItem(1, "Playstation 5", 500.0f, "Gaming Console", 5),
                        new StandardItem(1, "Playstation 5", 500.0f, "Gaming Console", 5),
                    true
                },

                {
                    new StandardItem(1, "Playstation 5", 500.0f, "Gaming Console", 5),
                    new StandardItem(1, "Playstation 5", 500.0f, "Electronics", 5),
                    false
                },

                {
                    new StandardItem(1, "Playstation 5", 500.0f, "Gaming Console", 5),
                    new StandardItem(1, "Playstation 5", 400.0f, "Gaming Console", 5),
                    false
                },

                {
                    new StandardItem(1, "Playstation 5", 500.0f, "Gaming Console", 5),
                    new StandardItem(2, "Playstation 4", 300.0f, "Gaming Console", 5),
                    false
                },
        };
    }

    @ParameterizedTest
    @MethodSource("equalsTestData")
    public void equals_equalDifferentStandardItems_boolean(StandardItem item1, StandardItem item2, boolean expected) {
        // Assert
        Assertions.assertEquals(expected, item1.equals(item2));
    }

}

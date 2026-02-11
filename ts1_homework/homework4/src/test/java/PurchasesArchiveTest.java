import cz.cvut.fel.ts1.archive.ItemPurchaseArchiveEntry;
import cz.cvut.fel.ts1.archive.PurchasesArchive;
import cz.cvut.fel.ts1.shop.Item;
import cz.cvut.fel.ts1.shop.Order;
import cz.cvut.fel.ts1.shop.StandardItem;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.*;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;

import static org.mockito.Mockito.*;

public class PurchasesArchiveTest {
    private StandardItem itemMock;
    private ItemPurchaseArchiveEntry itemPurchaseArchiveEntryMock;

    @BeforeEach
    public void initMockData() {
        itemMock = mock(StandardItem.class);
        itemPurchaseArchiveEntryMock = mock(ItemPurchaseArchiveEntry.class);
    }

    @Test
    public void printItemPurchaseStatistics_printStatisticsToConsole_statisticsPrintedInConsole() {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outputStream));

        try {
            // Declare
            StandardItem item1 = new StandardItem(1, "Playstation 5", 500.0f, "Gaming Console", 4);
            StandardItem item2 = new StandardItem(2, "Playstation 4", 400.0f, "Gaming Console", 5);

            HashMap<Integer, ItemPurchaseArchiveEntry> itemPurchaseArchive = new HashMap<>();
            itemPurchaseArchive.put(item1.getID(), new ItemPurchaseArchiveEntry(item1));
            itemPurchaseArchive.put(item2.getID(), new ItemPurchaseArchiveEntry(item2));

            PurchasesArchive purchasesArchive = new PurchasesArchive(itemPurchaseArchive, new ArrayList<>());

            // Act
            purchasesArchive.printItemPurchaseStatistics();

            // Assert
            String output = outputStream.toString().trim();

            Assertions.assertTrue(output.contains("ITEM PURCHASE STATISTICS:"));
            Assertions.assertTrue(output.contains("Playstation 5"));
            Assertions.assertTrue(output.contains("Playstation 4"));
            Assertions.assertTrue(output.contains("Gaming Console"));
            Assertions.assertTrue(output.contains("1 TIMES"));

        } finally {
            System.setOut(originalOut);
        }
    }

    @Test
    public void getHowManyTimesHasBeenItemSold_defaultValueOfHowManyTimesHasBeenItemSold_five() {
        // Declare
        when(itemMock.getID()).thenReturn(1);
        when(itemPurchaseArchiveEntryMock.getCountHowManyTimesHasBeenSold()).thenReturn(5);

        HashMap<Integer, ItemPurchaseArchiveEntry> itemPurchaseArchive = new HashMap<>();
        itemPurchaseArchive.put(1, itemPurchaseArchiveEntryMock);

        PurchasesArchive purchasesArchive = new PurchasesArchive(itemPurchaseArchive, new ArrayList<>());

        // Act
        int resultCountSoldItem = purchasesArchive.getHowManyTimesHasBeenItemSold(itemMock);

        // Assert
        Assertions.assertEquals(5, resultCountSoldItem);
    }

    @Test
    public void getHowManyTimesHasBeenItemSold_itemDoesNotExist_zero() {
        // Declare
        when(itemMock.getID()).thenReturn(1);
        when(itemPurchaseArchiveEntryMock.getCountHowManyTimesHasBeenSold()).thenReturn(5);

        HashMap<Integer, ItemPurchaseArchiveEntry> itemPurchaseArchive = new HashMap<>();

        PurchasesArchive purchasesArchive = new PurchasesArchive(itemPurchaseArchive, new ArrayList<>());

        // Act
        int resultCountSoldItem = purchasesArchive.getHowManyTimesHasBeenItemSold(itemMock);

        // Assert
        Assertions.assertEquals(0, resultCountSoldItem);
    }

    @Test
    public void putOrderToPurchasesArchive_itemIsInEntry_increasedCountHowManyTimesHasBeenSoldWasCalled() {
        // Decklare
        when(itemMock.getID()).thenReturn(1);

        ArrayList<Item> items = new ArrayList<>();
        items.add(itemMock);

        Order orderMock = mock(Order.class);
        when(orderMock.getItems()).thenReturn(items);

        ItemPurchaseArchiveEntry itemPurchaseArchiveEntryMock = mock(ItemPurchaseArchiveEntry.class);

        HashMap<Integer, ItemPurchaseArchiveEntry> itemPurchaseArchive = new HashMap<>();
        itemPurchaseArchive.put(1, itemPurchaseArchiveEntryMock);

        PurchasesArchive purchasesArchive = new PurchasesArchive(itemPurchaseArchive, new ArrayList<>());

        // Act
        purchasesArchive.putOrderToPurchasesArchive(orderMock);

        // Assert
        verify(itemPurchaseArchiveEntryMock).increaseCountHowManyTimesHasBeenSold(1);
    }

    @Test
    public void putOrderToPurchasesArchive_itemIsNotInEntry_addedNewItemPurchaseArchiveEntryToItemPurchaseArchive() {
        // Decklare
        when(itemMock.getID()).thenReturn(1);

        ArrayList<Item> items = new ArrayList<>();
        items.add(itemMock);

        Order orderMock = mock(Order.class);
        when(orderMock.getItems()).thenReturn(items);

        HashMap<Integer, ItemPurchaseArchiveEntry> itemPurchaseArchive = new HashMap<>();

        PurchasesArchive purchasesArchive = new PurchasesArchive(itemPurchaseArchive, new ArrayList<>());

        // Act
        purchasesArchive.putOrderToPurchasesArchive(orderMock);

        // Assert
        int resultItemSoldCount = purchasesArchive.getHowManyTimesHasBeenItemSold(itemMock);
        Assertions.assertEquals(1, resultItemSoldCount);
    }

    @Test
    public void putOrderToPurchasesArchive_orderIsNull_error() {
        // Decklare
        PurchasesArchive purchasesArchive = new PurchasesArchive(new HashMap<>(), new ArrayList<>());

        // Assert
        Assertions.assertThrows(NullPointerException.class, () -> {
            purchasesArchive.putOrderToPurchasesArchive(null);
        });
    }



}

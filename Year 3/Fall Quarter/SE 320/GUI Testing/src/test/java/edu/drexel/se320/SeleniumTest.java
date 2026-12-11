// Based on the example code at https://www.selenium.dev/documentation/
package edu.drexel.se320;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.WebDriverWait;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class SeleniumTest {

    // UPDATE THIS PATH
    protected final String uiPath = "file:///C:/home/USER/College/Drexel/Pre-Junior%20Fall%20Quarter/SE%20320/GUI%20Testing/web/index.html";

    @Test
    public void testControlsAreHiddenOnStart() {
        WebDriver driver = new FirefoxDriver();
        try {
            driver.get(uiPath);

            // Verify the controls are hidden on start
            WebElement controls = driver.findElement(By.id("controls1"));
            assertEquals("none", controls.getCssValue("display"), "Add items should be hidden on start");
        } finally {
            driver.quit();
        }
    }

    @Test
    public void testControlsAreDisplayed() {
        WebDriver driver = new FirefoxDriver();
        try {
            driver.get(uiPath);

            // Verify the controls are hidden on start
            WebElement controls = driver.findElement(By.id("controls1"));
            assertEquals("none", controls.getCssValue("display"), "Add items should be hidden on start");
    
            // Click on the [+] button
            WebElement plusButton = driver.findElement(By.id("controls1plus"));
            plusButton.click();
    
            // Verify the controls are displayed
            assertEquals("block", controls.getCssValue("display"), "Add items should be visible");
        } finally {
            driver.quit();
        }
    }

    @Test
    public void testControlsAreHiddenWhenPressed() {
        WebDriver driver = new FirefoxDriver();
        try {
            driver.get(uiPath);

            // Verify the controls are hidden on start
            WebElement controls = driver.findElement(By.id("controls1"));
            assertEquals("none", controls.getCssValue("display"), "Add items should be hidden on start");
    
            // Click on the [+] button
            WebElement plusButton = driver.findElement(By.id("controls1plus"));
            plusButton.click();
    
            // Verify the controls are displayed
            assertEquals("block", controls.getCssValue("display"), "Add items should be visible");
    
            // Click on the [-] button 
            WebElement minusButton = driver.findElement(By.id("controls1minus"));
            minusButton.click();
    
            // Verify the controls are hidden again
            assertEquals("none", controls.getCssValue("display"), "Add items should be hidden");
        } finally {
            driver.quit();
        }
    }
    
    @Test
    public void testAddOneItem() {
        WebDriver driver = new FirefoxDriver();
        try {
            driver.get(uiPath);
            // Find the + to click to display the form to add a todo
            // Looking up by the id, not the name attribute
            WebElement elt = driver.findElement(By.id("controls1plus"));

            // Click on the [+]
            elt.click();

            // Find the form field
            WebElement input = driver.findElement(By.id("itemtoadd"));

            // Make up a todo
            input.sendKeys("Item 1");

            // Find and click the "Add to list" button
            WebElement addButton = driver.findElement(By.id("addbutton"));
            addButton.click();

            /* The first element added to the list will have id "item1"
             * Subsequent list items will have IDs item2, item3, etc.
             * Arguably this is too brittle, but rather than forcing you
             * all to become experts on the DOM, you may assume this is done
             * correctly, and/or you're testing this functionality implicitly. */
            WebElement li = driver.findElement(By.id("item1"));
            // We use startsWith because getText includes the text of the Delete button
            assertTrue(li.getText().startsWith("Item 1"), "Checking correct text for one added element");
        } finally {
            driver.quit();
        }
    }

    @Test
    public void testAddTwoItems() {
        WebDriver driver = new FirefoxDriver();
        try {
            driver.get(uiPath);
            driver.findElement(By.id("controls1plus")).click();

            // Add two items
            WebElement input = driver.findElement(By.id("itemtoadd"));
            input.sendKeys("Item 1");
            driver.findElement(By.id("addbutton")).click();
            input.clear();
            input.sendKeys("Item 2");
            driver.findElement(By.id("addbutton")).click();

            // Verify there are two items in the list
            WebElement li1 = driver.findElement(By.id("item1"));
            assertTrue(li1.getText().startsWith("Item 1"), "Item 1 should be in the list");
            WebElement li2 = driver.findElement(By.id("item2"));
            assertTrue(li2.getText().startsWith("Item 2"), "Item 2 should be in the list");
        } finally {
            driver.quit();
        }
    }
    
    @Test
    public void testAddThreeItems() {
        WebDriver driver = new FirefoxDriver();
        try {
            driver.get(uiPath);
            driver.findElement(By.id("controls1plus")).click();

            // Add three items
            WebElement input = driver.findElement(By.id("itemtoadd"));
            WebElement addButton = driver.findElement(By.id("addbutton"));
            for (int i = 1; i < 4; i++) {
                input.sendKeys("Item " + i);
                addButton.click();
                input.clear();
            }

            // Verify there are three items in the list
            for (int i = 1; i < 4; i++) {
                WebElement li = driver.findElement(By.id("Item" + i));
                assertTrue(li.getText().startsWith("Item " + i), "Item " + i + " should be in the list");
            }
        } finally {
            driver.quit();
        }
    }

    @Test
    public void testDeleteOneItemFromOneItemList() {
        WebDriver driver = new FirefoxDriver();
        try {
            driver.get(uiPath);
            driver.findElement(By.id("controls1plus")).click();

            // Add the item
            WebElement input = driver.findElement(By.id("itemtoadd"));
            input.sendKeys("Item to delete");
            driver.findElement(By.id("addbutton")).click();

            // Delete the item
            WebElement deleteButton = driver.findElement(By.id("button1"));
            deleteButton.click();

            // Verify the item is removed
            assertTrue(driver.findElements(By.id("item1")).isEmpty(), "Item should be deleted");
        } finally {
            driver.quit();
        }
    }

    @Test
    public void testDeleteFirstItemFromTwoItemList() {
        WebDriver driver = new FirefoxDriver();
        try {
            driver.get(uiPath);
            driver.findElement(By.id("controls1plus")).click();

            // Add three items
            WebElement input = driver.findElement(By.id("itemtoadd"));
            WebElement addButton = driver.findElement(By.id("addbutton"));
            input.sendKeys("Item to delete");
            addButton.click();
            input.clear();
            input.sendKeys("Item to keep");
            addButton.click();

            // Delete the first item
            WebElement deleteButton = driver.findElement(By.id("button1"));
            deleteButton.click();

            // Verify the first item is removed
            assertTrue(driver.findElements(By.id("item1")).isEmpty(), "First item should be deleted");

            // Verify the second item still exist
            WebElement firstItem = driver.findElement(By.id("item2"));
            assertTrue(firstItem.getText().contains("Item to keep"), "Second item should still exist");
        } finally {
            driver.quit();
        }
    }

    @Test
    public void testDeleteSecondItemFromTwoItemList() {
        WebDriver driver = new FirefoxDriver();
        try {
            driver.get(uiPath);
            driver.findElement(By.id("controls1plus")).click();

            // Add two items
            WebElement input = driver.findElement(By.id("itemtoadd"));
            WebElement addButton = driver.findElement(By.id("addbutton"));
            input.sendKeys("Item to keep");
            addButton.click();
            input.clear();
            input.sendKeys("Item to delete");
            addButton.click();

            // Delete the second item
            WebElement deleteButton = driver.findElement(By.id("button2"));
            deleteButton.click();

            // Verify the second item is removed
            assertTrue(driver.findElements(By.id("item2")).isEmpty(), "Second item should be deleted");

            // Verify the first item still exist
            WebElement firstItem = driver.findElement(By.id("item1"));
            assertTrue(firstItem.getText().contains("Item to keep"), "First item should still exist");
        } finally {
            driver.quit();
        }
    }

    @Test
    public void testDeleteTwoItemsFromThreeItemList() {
        WebDriver driver = new FirefoxDriver();
        try {
            driver.get(uiPath);
            driver.findElement(By.id("controls1plus")).click();

            // Add two items
            WebElement input = driver.findElement(By.id("itemtoadd"));
            WebElement addButton = driver.findElement(By.id("addbutton"));
            input.sendKeys("Item to keep");
            addButton.click();
            input.clear();
            input.sendKeys("Item to delete");
            addButton.click();
            input.clear();
            input.sendKeys("Item to delete");
            addButton.click();

            // Delete the second and third item
            WebElement deleteButton2 = driver.findElement(By.id("button2"));
            WebElement deleteButton3 = driver.findElement(By.id("button3"));
            deleteButton2.click();
            deleteButton3.click();

            // Verify the second and third item is removed
            assertTrue(driver.findElements(By.id("item2")).isEmpty(), "Second item should be deleted");
            assertTrue(driver.findElements(By.id("item3")).isEmpty(), "Third item should be deleted");

            // Verify the first item still exist
            WebElement firstItem = driver.findElement(By.id("item1"));
            assertTrue(firstItem.getText().contains("Item to keep"), "First item should still exist");
        } finally {
            driver.quit();
        }
    }

    @Test
    public void testDeleteAllItemsFromThreeItemList() {
        WebDriver driver = new FirefoxDriver();
        try {
            driver.get(uiPath);
            driver.findElement(By.id("controls1plus")).click();

            // Add three items
            WebElement input = driver.findElement(By.id("itemtoadd"));
            WebElement addButton = driver.findElement(By.id("addbutton"));
            for (int i = 0; i < 3; i++) {
                input.sendKeys("Item to delete");
                addButton.click();
                input.clear();
            }

            // Delete all the items
            for (int i = 1; i < 4; i++) {
                WebElement deleteButton = driver.findElement(By.id("button" + i));
                deleteButton.click();
            }

            // Verify all the items are removed
            for (int i = 1; i < 4; i++) {
                assertTrue(driver.findElements(By.id("item" + i)).isEmpty(), "Item " + i + " should be deleted");
            }
        } finally {
            driver.quit();
        }
    }

    @Test
    public void testThreeItemLimit() {
        WebDriver driver = new FirefoxDriver();
        try {
            driver.get(uiPath);
            driver.findElement(By.id("controls1plus")).click();

            WebElement input = driver.findElement(By.id("itemtoadd"));
            WebElement addButton = driver.findElement(By.id("addbutton"));
            for (int i = 1; i <= 3; i++) {
                input.sendKeys("item " + i);
                addButton.click();
                input.clear();
            }

            // Verify that add button is hidden
            assertTrue(addButton.isDisplayed() == false, "Add button should be hidden after 3 items");
        } finally {
            driver.quit();
        }
    }

    @Test
    public void testAddButtonReappears() {
        WebDriver driver = new FirefoxDriver();
        try {
            driver.get(uiPath);
            driver.findElement(By.id("controls1plus")).click();

            WebElement input = driver.findElement(By.id("itemtoadd"));
            WebElement addButton = driver.findElement(By.id("addbutton"));
            for (int i = 1; i <= 3; i++) {
                input.sendKeys("item " + i);
                addButton.click();
                input.clear();
            }

            // Delete the first item
            driver.findElement(By.id("button1")).click();

            // Verify that add button is visible
            assertTrue(addButton.isDisplayed(), "Add button should reappear after removing an item");
        } finally {
            driver.quit();
        }
    }
}
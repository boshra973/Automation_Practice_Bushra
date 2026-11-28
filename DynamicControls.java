package tests.DynamicLoading;

import baseTest.BaseTests;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.DynamicControlsPage;

public class DynamicControls extends BaseTests {

    private DynamicControlsPage page;

    @BeforeMethod
    public void openPage() {
        driver.get("https://the-internet.herokuapp.com/dynamic_controls");
        page = new DynamicControlsPage(driver);
    }

    // Test Case 1: Remove -> verify removed
    @Test(priority = 1)
    public void testRemoveCheckbox() {
        page.clickRemoveOrAdd();
        Assert.assertTrue(page.isCheckboxRemoved(), "Checkbox should be removed");
        Assert.assertEquals(page.getMessage(), "It's gone!");
    }

    // Test Case 2: check -> remove -> verify removed -> add -> verify added
    @Test(priority = 2)
    public void testCheckRemoveAndAddCheckbox() {
        page.clickCheckbox();
        Assert.assertTrue(page.isCheckboxSelected(), "Checkbox should be checked");

        page.clickRemoveOrAdd();
        Assert.assertTrue(page.isCheckboxRemoved(), "Checkbox should be removed");
        Assert.assertEquals(page.getMessage(), "It's gone!");

        page.clickRemoveOrAdd();
        Assert.assertTrue(page.isCheckboxAdded(), "Checkbox should be added back");
        Assert.assertEquals(page.getMessage(), "It's back!");
    }

    // Test Case 3: enable -> verify enabled
    @Test(priority = 3)
    public void testEnableInput() {
        page.clickEnableOrDisable();
        Assert.assertTrue(page.isInputEnabled(), "Input should be enabled");
        Assert.assertEquals(page.getMessage(), "It's enabled!");
    }

    // Test Case 4: enable -> verify -> type text -> validate -> disable -> verify disabled
    @Test(priority = 4)
    public void testEnableTypeAndDisableInput() {
        page.clickEnableOrDisable();
        Assert.assertTrue(page.isInputEnabled(), "Input should be enabled");

        String text = "Hello Selenium";
        page.typeText(text);
        Assert.assertEquals(page.getTypedText(), text);

        page.clickEnableOrDisable();
        Assert.assertTrue(page.isInputDisabled(), "Input should be disabled");
        Assert.assertEquals(page.getMessage(), "It's disabled!");
    }
}
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DynamicControlsPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    //private final By checkbox = By.cssSelector("#checkbox input[type='checkbox']");
    private final By checkbox = By.cssSelector("input[type='checkbox']");
    private final By removeAddButton = By.cssSelector("#checkbox-example button");
    private final By enableDisableButton = By.cssSelector("#input-example button");
    private final By textInput = By.cssSelector("#input-example input[type='text']");
    private final By message = By.id("message");

    public DynamicControlsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    //Check box
    public void clickCheckbox() {
        wait.until(ExpectedConditions.elementToBeClickable(checkbox)).click();
    }

    public boolean isCheckboxSelected() {
        return driver.findElement(checkbox).isSelected();
    }

    private final By loading = By.id("loading");
    public void clickRemoveOrAdd() {
        wait.until(ExpectedConditions.elementToBeClickable(removeAddButton)).click();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(loading));
    }

    public boolean isCheckboxRemoved() {
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(checkbox));
    }

    public boolean isCheckboxAdded() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(checkbox)).isDisplayed();
    }


    public void clickEnableOrDisable() {
        wait.until(ExpectedConditions.elementToBeClickable(enableDisableButton)).click();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(loading));
    }

    public boolean isInputEnabled() {
        return wait.until(ExpectedConditions.elementToBeClickable(textInput)).isEnabled();
    }

    public boolean isInputDisabled() {
        WebElement input = driver.findElement(textInput);
        return wait.until(d -> !input.isEnabled());
    }

    public void typeText(String text) {
        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(textInput));
        input.clear();
        input.sendKeys(text);
    }

    public String getTypedText() {
        return driver.findElement(textInput).getAttribute("value");
    }
    public String getMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(message)).getText();
    }
}
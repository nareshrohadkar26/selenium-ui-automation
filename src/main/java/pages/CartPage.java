package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {

    WebDriver driver;

    By backpackItem = By.xpath("//div[text()='Sauce Labs Backpack']");
    By bikeLightItem = By.xpath("//div[text()='Sauce Labs Bike Light']");
    By checkoutBtn = By.id("checkout");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isBackpackDisplayed() {
        return driver.findElement(backpackItem).isDisplayed();
    }

    public boolean isBikeLightDisplayed() {
        return driver.findElement(bikeLightItem).isDisplayed();
    }

    public void clickCheckout() {
        driver.findElement(checkoutBtn).click();
    }
}
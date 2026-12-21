package com.yourname.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import java.util.List;

public class SauceDemoCartPage {
    WebDriver driver;

    private static final By CART_BADGE = By.cssSelector("span.shopping_cart_badge");

    // Constructor
    public SauceDemoCartPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Elements
    @FindBy(css = "span.title")
    WebElement title;

    @FindBy(css = "button[id*='remove']")
    WebElement removeButton;

    @FindBy(css = "div.inventory_item_name ")
    List <WebElement> product;

    @FindBy(css = "button#continue-shopping")
    WebElement continueShoppingButton;

    @FindBy(css = "button#checkout")
    WebElement checkoutButton;

    public String getCartTitle() {
        new WebDriverWait(driver, Duration.ofSeconds(5))  // wait up to 5 seconds
            .until(ExpectedConditions.visibilityOf(title));

        return title.getText();
    }

    public String getFirstProductName() {
        if (product.isEmpty()) {
            return "";
        }
        return product.get(0).getText();
    }

    public boolean areButtonsVisible() {
        return continueShoppingButton.isDisplayed() && checkoutButton.isDisplayed();
    }

    public void removeFromCart() {
        removeButton.click();
    }

    // True when the cart badge is removed from the DOM or hidden within 10 seconds.
    public boolean isCartBadgeNotVisible() {
        try {
            return new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.invisibilityOfElementLocated(CART_BADGE));
        } catch (TimeoutException e) {
            return false;
        }
    }

    public void continueInShopping() {
        continueShoppingButton.click();
    }
}

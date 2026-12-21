package com.yourname.selenium.pages;

import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.yourname.selenium.fixtures.DateUtils;

import org.openqa.selenium.support.ui.ExpectedConditions;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.ArrayList;

public class SauceDemoProductsPage {
    WebDriver driver;
    String date;

    // Constructor
    public SauceDemoProductsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        date = DateUtils.getCurrentFormattedDateTime();
    }

    // Elements
    @FindBy(css = "div.header_secondary_container")
    WebElement title;

    @FindBy(css = "button[id*='add']")
    List <WebElement> addToBasket;

    @FindBy(css = "button[id*='remove']")
    WebElement removeButton;

    @FindBy(css = "span.shopping_cart_badge")
    WebElement cartBadge;

    @FindBy(css = "div.inventory_item_name ")
    List <WebElement> product;

    @FindBy(css = "button#react-burger-menu-btn")
    WebElement hamburgerMenu;

    @FindBy(css = "a#logout_sidebar_link")
    WebElement logoutButton;

    @FindBy(css = "a.bm-item.menu-item")
    List <WebElement> menuItem;

    // Optional: Add meaningful check/assertion here
    public boolean isTitleVisible() {
        new WebDriverWait(driver, Duration.ofSeconds(15))
            .until(ExpectedConditions.visibilityOf(title));

        // System.out.println("Title is visible: " + title.getText());
        return title.isDisplayed() && addToBasket.get(0).isDisplayed();
    }

    public void addFirstProductToBasket() {
        // System.out.println("Number of products available to add to basket: " + addToBasket.size());
        if (!addToBasket.isEmpty()) {
            addToBasket.get(0).click();
        }
    }

    public boolean isRemoveButtonVisible() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
            .until(ExpectedConditions.visibilityOf(removeButton));

        // System.out.println("Remove button is visible: " + removeButton.getText());
        return removeButton.isDisplayed();
    }

    public boolean isCartBadgeVisible() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
            .until(ExpectedConditions.visibilityOf(cartBadge));

        // System.out.println("Cart badge is visible: " + cartBadge.getText());
        return cartBadge.isDisplayed();
    }

    public void waitFor(WebElement element) {
        new WebDriverWait(driver, Duration.ofSeconds(10))
            .until(ExpectedConditions.visibilityOf(element));
    }

    public String getProductText() {
        if (product != null && product.size() > 0) {
            // System.out.println("First product text: " + product.get(0).getText());
            String firstProductText = product.get(0).getText();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("outputProduct.txt", true))) {
            writer.write(firstProductText);
            writer.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }

            return firstProductText;

        } else {
        // System.out.println("No products found.");
        return "";
        }
    }

    public void goToCart() {
        cartBadge.click();
    }

    public void logout() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // Open hamburger menu
        wait.until(ExpectedConditions.elementToBeClickable(hamburgerMenu));
        hamburgerMenu.click();

        // Wait until sidebar is visible
        wait.until(ExpectedConditions.visibilityOfElementLocated(
            org.openqa.selenium.By.cssSelector("div.bm-menu")
        ));

        // Wait until logout button is visible and clickable
        wait.until(ExpectedConditions.visibilityOf(logoutButton));

        wait.until(ExpectedConditions.elementToBeClickable(logoutButton));

        // Click logout
        logoutButton.click();
    }

    public List<String> getTexts() {
        List <String> texts = new ArrayList<>();
        for (WebElement item : menuItem) {
            // System.out.println(item.getText());
            texts.add(item.getText());
        }
        return texts;
    }

    // Opens the hamburger menu once and clicks the item whose text matches.
    public void clickSpecificButton(String text) {
        hamburgerMenu.click();
        new WebDriverWait(driver, Duration.ofSeconds(5))
            .until(ExpectedConditions.visibilityOfAllElements(menuItem));

        for (WebElement button : menuItem) {
            if (button.getText().equals(text)) {
                button.click();
                return; // stop here: the click can change the page and make the other items stale
            }
        }
        throw new NoSuchElementException("Menu item not found: " + text);
    }

    public void clickOnButtonFromMenu(String text) {
        clickSpecificButton(text);
    }

    public void getAllProductsName() {

        
        // try (BufferedWriter writer = new BufferedWriter(new FileWriter("outputProducts.txt", true))) {
        //     for (WebElement productName : product) {
        //         writer.write(productName.getText());
        //         writer.newLine();
        //     }

        // } catch (IOException e) {
        //     e.printStackTrace();
        // }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("outputProductsName.txt", false))) {
            for (WebElement productName : product) {
                writer.write(date + " : " + productName.getText());
                writer.newLine();
            }
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    
    }
}

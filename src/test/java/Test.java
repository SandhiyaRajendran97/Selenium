import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class SauceDemoTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setup() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("https://www.saucedemo.com/");
    }

    @Test
    public void purchaseProduct() {

        // 1. Login
        driver.findElement(By.id("user-name"))
                .sendKeys("standard_user");

        driver.findElement(By.id("password"))
                .sendKeys("secret_sauce");

        driver.findElement(By.id("login-button"))
                .click();

        // Verify Products page
        WebElement productsTitle = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.className("title")));

        Assert.assertEquals(productsTitle.getText(), "Products");

        System.out.println("Login successful");

        // 2. Select a product
        String productName = "Sauce Labs Backpack";

        // 3. Add product to cart
        driver.findElement(
                        By.xpath("//div[text()='" + productName
                                + "']/ancestor::div[@class='inventory_item']//button"))
                .click();

        System.out.println("Product added to cart");

        // 4. Open cart
        driver.findElement(By.className("shopping_cart_link"))
                .click();

        // 5. Verify product name
        WebElement cartProduct = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.className("inventory_item_name")));

        Assert.assertEquals(cartProduct.getText(), productName);

        System.out.println("Product verified in cart");

        // 6. Click Checkout
        driver.findElement(By.id("checkout"))
                .click();

        // 7. Enter customer details
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("first-name"))).sendKeys("Sandhiya");

        driver.findElement(By.id("last-name"))
                .sendKeys("Rajendran");

        driver.findElement(By.id("postal-code"))
                .sendKeys("600001");

        // 8. Continue to overview
        driver.findElement(By.id("continue"))
                .click();

        // Verify Overview page
        WebElement overviewTitle = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.className("title")));

        Assert.assertEquals(overviewTitle.getText(), "Checkout: Overview");

        // 9. Verify product
        WebElement overviewProduct = driver.findElement(
                By.className("inventory_item_name"));

        Assert.assertEquals(overviewProduct.getText(), productName);

        // Verify price
        WebElement price = driver.findElement(
                By.className("inventory_item_price"));

        System.out.println("Product: " + overviewProduct.getText());
        System.out.println("Price: " + price.getText());

        Assert.assertTrue(price.isDisplayed());

        // 10. Finish order
        driver.findElement(By.id("finish"))
                .click();

        // 11. Verify Thank You message
        WebElement successMessage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.className("complete-header")));

        Assert.assertEquals(
                successMessage.getText(),
                "Thank you for your order!");

        System.out.println("Order completed successfully");
    }

    @AfterMethod
    public void tearDown() {

        driver.quit();
    }
}

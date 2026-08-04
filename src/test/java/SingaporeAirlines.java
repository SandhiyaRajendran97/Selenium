import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SingaporeAirlines {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        JavascriptExecutor Scroll = (JavascriptExecutor) driver;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        driver.manage().window().maximize();
        driver.get("https://www.singaporeair.com/");

        try {
            wait.until(ExpectedConditions.elementToBeClickable
                    (By.xpath("//button[text()='Accept']"))).click();
        }catch (Exception e){
            System.out.println("Cookie pop up not displayed");


        }

        Scroll.executeScript("window.scrollBy(0,500);");

        WebElement from =driver.findElement(By.xpath("//input[@id='flightOrigin1']"));
        from.sendKeys(Keys.CONTROL + "a");
        from.sendKeys("Chennai");
        from.click();
        from.sendKeys(Keys.ENTER);

        WebElement To =driver.findElement(By.xpath("//input[@id='bookFlightDestination']"));
        To.sendKeys(Keys.CONTROL + "a");
        To.sendKeys("Singapore");
        To.click();
        To.sendKeys(Keys.ENTER);

        WebElement date = driver.findElement(By.xpath("//input[@id='departDate1']"));
        date.click();

        Scroll.executeScript("window.scrollBy(0,500);");

        driver.findElement(By.xpath("//li[@date-data='2026-08-08']")).click();
        driver.findElement(By.xpath("//li[@date-data='2026-09-11']")).click();

        Scroll.executeScript("window.scrollBy(0,400);");

        wait.until(ExpectedConditions.elementToBeClickable
                (By.xpath("//button[text()='Done']"))).click();

        Scroll.executeScript("window.scrollBy(0,-300);");

        wait.until(ExpectedConditions.elementToBeClickable
                (By.xpath("//button[@id='submitbtn']"))).click();

        wait.until(ExpectedConditions.elementToBeClickable
                (By.xpath("//button[text()='TRY NOW']"))).click();

       // wait.until(ExpectedConditions.elementToBeClickable
                //(By.xpath("//div[@id='rc-anchor-container']"))).click();

        //driver.findElement(By.xpath("//div[@id='rc-imageselect']//child::strong")).isSelected();

        wait.until(ExpectedConditions.elementToBeClickable
                (By.xpath("(//div[@class='twp']//child::div[text()='Price'])[2]"))).click();


        driver.findElement(By.xpath("(//button[@id='choose-flight-bound-card-fare-family']//child::span[text()='72,099'])[1]")).click();
        Scroll.executeScript("window.scrollBy(0,300);");

        driver.findElement(By.xpath("(//button[@aria-label='Select']//child::span[text()='Select'])[2]")).click();

        driver.findElement(By.xpath("(//div[@class='twp inline-block']//child::span[text()='Flight details'])[4]")).click();

        driver.findElement(By.xpath("//div[@class='absolute right-4 top-4 z-50']")).click();

        driver.navigate().back();

        driver.close();








    }
}

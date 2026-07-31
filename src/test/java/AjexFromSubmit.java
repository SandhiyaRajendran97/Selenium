import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AjexFromSubmit {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        JavascriptExecutor Scroll = (JavascriptExecutor) driver;

        driver.get("https://www.testmuai.com/selenium-playground/?utm_source=chatgpt.com");
        driver.findElement(By.xpath("//a[text()='Ajax Form Submit']")).click();
        driver.findElement(By.xpath("//input[@id='title']")).sendKeys("Sandhiya");
        Scroll.executeScript("window.scrollBy(0,200);");
        driver.findElement(By.xpath("//textarea[@id='description']")).sendKeys("If you're looking for Forensic Science " +
                "colleges in Chennai, these are the main options:");
        driver.findElement(By.xpath("//input[@id='btn-submit']")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        wait.until(ExpectedConditions.textToBe(By.xpath("//div[@id='submit-control']"), "Form submitted Successfully!"));

        String Actual = driver.findElement(By.xpath("//div[@id='submit-control']")).getText();
        String expect = "Form submitted Successfully!";


        if (Actual.equals(expect)) {
            System.out.println("Pass");

        } else {
            System.out.println("Fail");
        }
driver.quit();
    }
}

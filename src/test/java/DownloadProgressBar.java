import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DownloadProgressBar {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.testmuai.com/selenium-playground/?utm_source=chatgpt.com");
        driver.findElement(By.xpath("//a[text()='JQuery Download Progress bars']")).click();
        driver.findElement(By.xpath("//button[text()='Start Download']")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));
        wait.until(ExpectedConditions.textToBe(By.xpath("//div[@class='progress-label']"),"Complete!"));

        String Actual= driver.findElement(By.xpath("//div[@class='progress-label']")).getText();
        String expect = "Complete!";

        if(Actual.equals(expect)){
            System.out.println("Pass");
        }else{
            System.out.println("Fail");
        }
driver.quit();
    }
}

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class ProgressBarDemo {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.testmuai.com/selenium-playground/?utm_source=chatgpt.com");

        driver.findElement(By.xpath("//a[text()='Bootstrap Progress bar']")).click();

        driver.findElement(By.xpath("//button[@id='dwnBtn']")).click();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
        String verify = driver.findElement(By.xpath("//p[text()='Download completed!']")).getText();
        String verified = "Download completed!";

        if(verify.equals(verified)){
            System.out.println("Pass");
        }else{
            System.out.println("Fail");

            driver.quit();
        }
    }
}

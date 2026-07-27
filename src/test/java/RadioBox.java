import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import javax.xml.transform.Source;
import java.time.Duration;

public class RadioBox {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.testmuai.com/selenium-playground/?utm_source=chatgpt.com");

        JavascriptExecutor Scroll = (JavascriptExecutor) driver;
        Scroll.executeScript("window.scrollBy(0,500);");

        WebElement buttons=driver.findElement(By.xpath("//a[text()='Radio Buttons Demo']"));
        buttons.click();

        Scroll.executeScript("window.scrollBy(0,500);");
        WebElement male=driver.findElement(By.xpath("(//input[@value='Male'])[2]"));
        male.click();

        WebElement age = driver.findElement(By.xpath("//input[@value='5 - 15']"));
        age.click();

        driver.findElement(By.xpath("//button[text()='Get values']")).click();

        String actualresult = driver.findElement(By.className("groupradiobutton")).getText();
        String expectedresult = "Gender : Male, Age : 5 - 15";

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

        if(actualresult.equals(expectedresult)){
            System.out.println("Fail:Message male is not shown");

        }else{
            System.out.println("Pass:Message male is shown");
        }

        driver.quit();

    }
}

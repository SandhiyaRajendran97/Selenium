import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class CheckBoxDemo {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.testmuai.com/selenium-playground/?utm_source=chatgpt.com");
        //JavascriptExecutor scroll =(JavascriptExecutor) driver;
        //scroll.executeScript("window.scrollBy(0.500);");

        driver.findElement(By.xpath("//a[text()='Checkbox Demo']")).click();
        WebElement box = driver.findElement(By.xpath("(//input[@type='checkbox'])[1]"));
        box.click();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

        String ActualText = driver.findElement(By.xpath("//p[text()='Checked!']")).getText();
        String expectedText = "Checked!";
        if (ActualText.equals(expectedText)) {
            System.out.println("Pass");

        } else {
            System.out.println("Fail");

        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        box.click();
        if(!box.isSelected()){
            System.out.println("Pass");
        }else {
            System.out.println("Fail");
        }

        box.click();
        WebElement check = driver.findElement(By.xpath("//p[text()='Checked!']"));
        check.getText();
        if(!check.isEnabled()) {
            System.out.println("Displayed");
        }else{
            System.out.println("Not Displayed");
        }

      driver.quit();
    }
}


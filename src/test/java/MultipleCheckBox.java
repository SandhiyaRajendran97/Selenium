import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class MultipleCheckBox {
    public static void main(String[] args) {
       WebDriver driver = new ChromeDriver();
       driver.manage().window().maximize();
       driver.get("https://www.testmuai.com/selenium-playground/checkbox-demo/");

        JavascriptExecutor scroll =(JavascriptExecutor) driver;
        scroll.executeScript("window,scrollBy(0,500);");

        WebElement demo=driver.findElement(By.xpath("//button[text()='Check All']"));
        demo.click();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        if(!demo.isSelected()){
            System.out.println("Boxes are ticked");

        }else{
            System.out.println("Boxes are not ticked");
        }

        demo.click();

        if(!demo.isSelected()) {
            System.out.println("Boxes are unchecked");
        }else {
            System.out.println("Boxes are not unchecked");
        }

    driver.quit();
    }
}

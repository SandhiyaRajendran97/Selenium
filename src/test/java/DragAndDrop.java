import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import javax.swing.*;
import java.time.Duration;

public class DragAndDrop {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.testmuai.com/selenium-playground/?utm_source=chatgpt.com");
        JavascriptExecutor Scroll =(JavascriptExecutor) driver;
        WebElement drop =driver.findElement(By.xpath("//a[text()='Drag & Drop Sliders']"));
        drop.click();

        Scroll.executeScript("window.scrollBy(0,250);");
        WebElement drag=driver.findElement(By.xpath("//input[@value='15']"));
        Actions actions = new Actions(driver);
        Thread.sleep(20);
        actions.dragAndDropBy(drag,237,0).perform();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
        String actual = driver.findElement(By.xpath("//output[@id='rangeSuccess']")).getText();
        String expect = "95";

        if(actual.equals(expect)){
            System.out.println("Pass");
        }else{
            System.out.println("Fail");
        }



        //driver.quit();
    }
}

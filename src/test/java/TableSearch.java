import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class TableSearch {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        JavascriptExecutor Scroll = (JavascriptExecutor) driver;

        driver.get("https://www.testmuai.com/selenium-playground/?utm_source=chatgpt.com");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        Scroll.executeScript("window.scrollBy(0,500);");

        driver.findElement(By.xpath("//a[text()='Table Data Search']")).click();
        WebElement search= driver.findElement(By.xpath("//input[@id='task-table-filter']"));
                search.sendKeys("Halima Werknesh");

        String actual = driver.findElement(By.xpath("//div[@class='rounded-lg mt-10']//td[text()='Halima Werknesh']")).getText();
        String Expect = "2 ,Testing ,Halima Werknesh ,completed";

        if(actual.equals(Expect)){
            System.out.println("Pass");
        }else{
            System.out.println("Fail");
        }




    }
}

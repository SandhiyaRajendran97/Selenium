import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathTest {

    public static void  main(String[]args){
        WebDriver driver = new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.findElement(By.id("name")).sendKeys("sandhiya");
        driver.findElement(By.id("email")).sendKeys("sandhiyaraj@gmail.com");
        driver.findElement(By.id("phone")).sendKeys("987654321");
        driver.findElement(By.xpath("//textarea[@id='textarea']")).sendKeys("chennai");
        driver.findElement(By.className("start")).click();



    }

}

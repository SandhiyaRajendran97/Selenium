import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class AlertsDemo {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.testmuai.com/selenium-playground/?utm_source=chatgpt.com");
        JavascriptExecutor Scroll = (JavascriptExecutor) driver;

        driver.findElement(By.xpath("//a[text()='Javascript Alerts']")).click();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        driver.findElement(By.xpath("//button[text()='Click Me']")).click();
        Thread.sleep(30);
        driver.switchTo().alert().accept();

        Scroll.executeScript("window.scrollBy(0,100);");

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        WebElement confirm = driver.findElement(By.xpath("//p[text()='Confirm box:']//child::button"));
        confirm.click();
        Thread.sleep(30);
        driver.switchTo().alert().dismiss();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        String actualtext = driver.findElement(By.xpath("//p[@id='confirm-demo']")).getText();
        Thread.sleep(30);
        String expectedtext = "You pressed Cancel!";

        if(actualtext.equals(expectedtext)){
            System.out.println("Pass and confirmation cancel");
        }else{
            System.out.println("Fail and confirmation ok");
        }

        confirm.click();
        driver.switchTo().alert().dismiss();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

        String actual = driver.findElement(By.xpath("//p[@id='confirm-demo']")).getText();
        Thread.sleep(30);
        String expected = "You pressed OK!";

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        if(!actual.equals(expected)){
            System.out.println("Pass and confirmation ok");
        }else{
            System.out.println("Fail and confirmation cancel");
        }


        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        driver.findElement(By.xpath("//p[text()='Prompt box:']//button")).click();
        Thread.sleep(30);
        Alert press = driver.switchTo().alert();
        Thread.sleep(30);
        press.sendKeys("Sandhiya");
        Thread.sleep(30);
        press.accept();

        String act = driver.findElement(By.xpath("//p[@id='prompt-demo']")).getText();
        String expect = "You have entered 'sandhiya' ";

        if(!act.equals(expect)){
            System.out.println("Pass");
        }else {
            System.out.println("Fail");
        }





        driver.quit();

    }
}



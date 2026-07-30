import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.List;

public class DropDownDemo {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.lambdatest.com/selenium-playground?utm_source=chatgpt.com");
        JavascriptExecutor Scroll = (JavascriptExecutor) driver;

       driver.findElement(By.xpath("//a[text()='Select Dropdown List']")).click();
       Scroll.executeScript("window.scrollBy(0,300);");
//
//        WebElement Days = driver.findElement(By.xpath("//select[@id='select-demo']"));
//        Select day = new Select(Days);
//        day.selectByVisibleText("Friday");
//
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
//        WebElement drop = driver.findElement(By.xpath("//p[text()='Day selected :- Friday']"));
//
//        String actual = drop.getText();
//        String expected = "Day selected :- Friday";
//
//        System.out.println("Actual: " + actual);
//        System.out.println("Expected: " + expected);
//
//        if (actual.equals(expected)) {
//            System.out.println("Pass");
//        } else {
//            System.out.println("Fail");
//        }

        WebElement country = driver.findElement(By.xpath("//select[@id='multi-select']"));

        Select count =  new Select(country);
        count.selectByVisibleText("California");
        count.selectByVisibleText("Florida");
        count.selectByVisibleText("New Jersey");

        driver.findElement(By.xpath("//button[@id='printMe']")).click();

        String actual = driver.findElement(By.xpath("//option[@value='California']")).getText();

        String expected = "First selected option is : California";

        if(!actual.equals(expected)){
            System.out.println("Pass and the expected result came");
            System.out.println("Actual : "+ actual);
            System.out.println("Expected : "+ expected);


        }else{
            System.out.println("Fail and the expected result not came");
            System.out.println("Actual : "+ actual);
            System.out.println("Expected : "+ expected);
        }



        driver.quit();

    }

}

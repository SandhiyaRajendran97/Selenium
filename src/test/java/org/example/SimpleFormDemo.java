package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SimpleFormDemo {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.testmuai.com/selenium-playground/?utm_source=chatgpt.com");
    JavascriptExecutor scroll = (JavascriptExecutor) driver;
    scroll.executeScript("window.scrollBy(0,500);");

        WebElement demo = driver.findElement(By.xpath("//a[text()='Simple Form Demo']"));
        demo.click();

        String actualurl = driver.getCurrentUrl();

    if(actualurl.contains("simple-form-demo")) {
        System.out.println("Pass: URL contains simple form demo");
    } else{
        System.out.println("Fail: url does not contains simple form demo");
    }

    WebElement search=driver.findElement(By.xpath("//input[@id='user-message']"));
    search.sendKeys("Hello Selenium");

    driver.findElement(By.xpath("//button[@id='showInput']")).click();

    String actualText = "Hello Selenium";
        String expectedText = driver.findElement(By.id("message")).getText();

if(actualText.equals(expectedText)){
    System.out.println("Pass");
    System.out.println("Actual text = " + actualText);

} else{
    System.out.println("Fail");
    System.out.println("Actual text = " + actualText);
}

        //driver.quit();
    }
}



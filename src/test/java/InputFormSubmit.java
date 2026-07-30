import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class InputFormSubmit {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        JavascriptExecutor Scroll = (JavascriptExecutor) driver;

        driver.get("https://www.testmuai.com/selenium-playground/?utm_source=chatgpt.com");
        driver.findElement(By.xpath("//a[text()='Input Form Submit']")).click();

        Thread.sleep(50);
        Scroll.executeScript("window.scrollBy(0,500);");
        driver.findElement(By.xpath("//button[text()='Submit']")).click();

        WebElement name = driver.findElement(By.xpath("//input[@id='name']"));

        String actual = (String) Scroll.executeScript(
                "return arguments[0].validationMessage;", name);
        System.out.println(actual);

        String expected = "Please fill out this field.";

        if(actual.equals(expected)) {
            System.out.println("Pass");
        } else {
            System.out.println("Fail");
        }

        driver.findElement(By.xpath("//input[@id='name']")).sendKeys("Sandhiya");
        driver.findElement(By.xpath("//input[@id='inputEmail4']")).sendKeys("sandy@gnail.com");
        driver.findElement(By.xpath("//input[@id='inputPassword4']")).sendKeys("Sandy5212");
        driver.findElement(By.xpath("//input[@id='company']")).sendKeys("AbcCompany");
        Scroll.executeScript("window.scrollBy(0,500);");
        driver.findElement(By.xpath("//input[@id='websitename']")).sendKeys("https://www.testmuai.com/selenium-playground/input-form-demo/");
        WebElement country =driver.findElement(By.xpath("//select[@name='country']"));
        Select drop = new Select (country);
        drop.selectByVisibleText("Afghanistan");

        driver.findElement(By.xpath("//input[@id='inputCity']")).sendKeys("TamilNadu");
        driver.findElement(By.xpath("//input[@id='inputAddress1']")).sendKeys("123street");
        driver.findElement(By.xpath("//input[@id='inputAddress2']")).sendKeys("432street");
        driver.findElement(By.xpath("//input[@id='inputState']")).sendKeys("TamilNadu");
        driver.findElement(By.xpath("//input[@id='inputZip']")).sendKeys("607 106");
        driver.findElement(By.xpath("//button[text()='Submit']")).click();

        String act = driver.findElement(By.xpath("//p[@class='success-msg hidden']")).getText();

        String expect = "Thanks for contacting us, we will get back to you shortly.";

        if(act.equals(expect)){
            System.out.println("Pass");
            System.out.println(act);
            System.out.println(expect);
        }else{
            System.out.println("Fail");
        }





    }
}

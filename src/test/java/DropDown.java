import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDown {

    public static void main(String[]args){
        WebDriver driver = new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");

        WebElement selectTag =driver.findElement(By.xpath("//select[@id='country']"));
            Select dropDown = new Select(selectTag);
                dropDown.selectByVisibleText(" Canada ");

        WebElement colors = driver.findElement(By.xpath("//select[@id='colors']"));
            Select tab = new Select(colors);
            tab.selectByVisibleText(" Blue ");

        WebElement  Sorted = driver.findElement(By.xpath("//select[@id='animals']"));
            Select system = new Select(Sorted);
            system.selectByVisibleText("Cheetah");


    }

}

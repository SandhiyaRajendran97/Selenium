    import org.openqa.selenium.By;
    import org.openqa.selenium.WebDriver;
    import org.openqa.selenium.WebElement;
    import org.openqa.selenium.chrome.ChromeDriver;
    import org.openqa.selenium.support.ui.Select;

    public class MavenPractise {


        public static void main(String[] args) {
            WebDriver driver = new ChromeDriver();
            driver.get("https://testautomationpractice.blogspot.com/");
            driver.findElement(By.id("name")).sendKeys("sandhiya");
            driver.findElement(By.id("email")).sendKeys("sandhiya@gmail.com");
            driver.findElement(By.id("phone")).sendKeys("8754258396");
            driver.findElement
                    (By.xpath("//textarea[@id='textarea']")).sendKeys("chennai");
            driver.findElement(By.className("start")).click();

            //radio button
            driver.findElement(By.id("male")).click();

            //check box

            WebElement checkBox = driver.findElement(By.id("friday"));
            checkBox.click();

            //dropdown
            WebElement drop = driver.findElement(By.xpath("//select[@id='country']"));
            Select dropDown = new Select(drop);

            //dropDown.selectByIndex(5);
            //dropDown.selectByValue(" Australia ");

            dropDown.selectByVisibleText(" Canada ");

        }

    }

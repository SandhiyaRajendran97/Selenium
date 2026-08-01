import  java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

    public class TablePagination {

        public static void main(String[] args) {

            WebDriver driver = new ChromeDriver();

            driver.manage().window().maximize();

            driver.get("https://www.lambdatest.com/selenium-playground/table-pagination-demo");

            int totalRows = 0;

            // Get all pagination links
            List<WebElement> pages = driver.findElements(
                    By.xpath("//ul[@class='pagination']//li[not(contains(@class,'disabled'))]/a"));

            int totalPages = pages.size();

            for (int i = 1; i <= totalPages; i++) {

                // Click page number
                driver.findElement(By.linkText(String.valueOf(i))).click();

                // Get all rows on current page
                List<WebElement> rows = driver.findElements(
                        By.xpath("//table[@id='myTable']/tbody/tr"));

                totalRows += rows.size();

                // Print names (2nd column)
                for (WebElement row : rows) {

                    String name = row.findElement(By.xpath("./td[2]")).getText();

                    System.out.println(name);
                }
            }

            System.out.println("------------------------");
            System.out.println("Total Rows = " + totalRows);

            driver.quit();
        }
    }


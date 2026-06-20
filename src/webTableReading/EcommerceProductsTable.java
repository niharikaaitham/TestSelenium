package webTableReading;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class EcommerceProductsTable {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://velocityecommerceproject-agarb0aagdcvd7fy.canadacentral-01.azurewebsites.net/login");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("tab-admin"))); //Url to load

        driver.findElement(By.id("tab-admin")).click();
        driver.findElement(By.id("admin-username")).sendKeys("9923478750");
        driver.findElement(By.id("admin-password")).sendKeys("Velocity@123");

        driver.findElement(By.id("btn-admin-signin")).click(); //clicked on login button and then wait to load
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[contains(text(),'Dashboard Overview')]")));

        String dashboardText = driver.findElement(By.xpath("//h1[contains(text(),'Dashboard Overview')]")).getText();
        System.out.println(dashboardText);
        System.out.println(driver.findElement(By.xpath("//div[@class='admin-stat-card success']")).getText());
        System.out.println(driver.findElement(By.xpath("(//div[@class='admin-stat-card'])[1]")).getText());
        System.out.println(driver.findElement(By.xpath("//div[@class='admin-stat-card warning']")).getText());
        System.out.println(driver.findElement(By.xpath("//div[@class='admin-stat-card danger']")).getText());
        System.out.println(driver.findElement(By.xpath("(//div[@class='admin-stat-card'])[2]")).getText());

        driver.findElement(By.xpath("//a[text()='Products']")).click(); //clicked on products page
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[@class='admin-page-title']")));
        System.out.println(driver.findElement(By.xpath("//h1[@class='admin-page-title']")).getText());

        WebElement table = driver.findElement(By.xpath("//*[@class='admin-table']"));
        List<WebElement> rows = table.findElements(By.tagName("tr"));

        for (WebElement row : rows) {
            List<WebElement> cells = row.findElements(By.tagName("td"));
            if (cells.isEmpty()) {
                cells = row.findElements(By.tagName("th"));
            }
            for (WebElement cell : cells) {
                System.out.print(cell.getText() + "  \t");
            }
        }
        System.out.println();
        driver.quit();

    }

}

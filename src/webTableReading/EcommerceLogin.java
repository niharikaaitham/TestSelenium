package webTableReading;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class EcommerceLogin {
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
        String totalProducts = driver.findElement(By.xpath("//div[@class='admin-stat-card success']")).getText();
        String totalOrders = driver.findElement(By.xpath("(//div[@class='admin-stat-card'])[1]")).getText();
        String lowStockItems = driver.findElement(By.xpath("//div[@class='admin-stat-card warning']")).getText();
        String pendingOrders = driver.findElement(By.xpath("//div[@class='admin-stat-card danger']")).getText();
        String backOrders = driver.findElement(By.xpath("(//div[@class='admin-stat-card'])[2]")).getText();
        System.out.println(totalProducts);
        System.out.println(totalOrders);
        System.out.println(lowStockItems);
        System.out.println(pendingOrders);
        System.out.println(backOrders);

        driver.findElement(By.xpath("//a[text()='Products']")).click(); //clicked on products page
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[@class='admin-page-title']")));

        System.out.println(driver.findElement(By.xpath("//h1[@class='admin-page-title']")).getText());
//        driver.quit();
    }
}

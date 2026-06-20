package webdriverMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class IkeaApp {
    static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.next.co.uk/secure/account/Register");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//button[text()='REJECT NON-ESSENTIAL COOKIES']")).click();
//        driver.close();
        WebElement titleField = driver.findElement(By.cssSelector("#Title"));
        Select select = new Select(titleField);
        select.selectByIndex(2);

        driver.findElement(By.cssSelector("#FirstName")).sendKeys("Niharika");
        Thread.sleep(2000);

        driver.findElement(By.id("SignupButton")).click();
    }
}

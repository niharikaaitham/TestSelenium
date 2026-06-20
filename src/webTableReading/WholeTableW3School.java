package webTableReading;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class WholeTableW3School {
    static void main(String[] args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.get("https://www.w3schools.com/html/html_tables.asp");
        Thread.sleep(6000);
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
         WebElement declineButton = driver.findElement(By.xpath("//button[text()='Accept']"));
         declineButton.click();
//        WebElement table = driver.findElement(By.id("customers"));
//        JavascriptExecutor js=(JavascriptExecutor)driver;
//        js.executeScript("arguments[0].click()",declineButton);

    }
}

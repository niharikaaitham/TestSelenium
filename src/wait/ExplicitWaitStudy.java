package wait;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ExplicitWaitStudy {
    static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.get("https://www.redbus.in/");
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(6));
        //WebDriverWait-Selenium class, driver, Duration(java class)-parameters
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//button[@type='button'])[1]")));
        driver.findElement(By.xpath("(//button[@type='button'])[1]")).click();
    }
}

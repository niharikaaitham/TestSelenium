package wait;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ExplicitWait2 {
    static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.get("https://x.com/");
      WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(6));
      wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[text()='Continue with phone']")));
        driver.findElement(By.xpath("//p[text()='Continue with phone']")).click();
    }
}

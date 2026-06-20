package wait;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaticWait {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.redbus.in/");
        Thread.sleep(4000);
        driver.manage().window().maximize();
        WebElement accountButton = driver.findElement(By.xpath("(//button[@type='button'])[1]"));
        accountButton.click();
        System.out.println(accountButton.getText());
    }
}

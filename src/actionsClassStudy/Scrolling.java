package actionsClassStudy;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Scrolling {
    static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.next.co.uk/");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        WebElement rejectCookies = driver.findElement(By.xpath("//button[text()='REJECT NON-ESSENTIAL COOKIES']"));
        rejectCookies.click();
        Thread.sleep(2000);
        WebElement brandInFocus = driver.findElement(By.xpath("//h7[text()='BRANDS IN FOCUS']"));

        Actions action = new Actions(driver);
//        action.scrollToElement(brandInFocus).perform();
        action.scrollByAmount(1500, 3700).perform();
        Thread.sleep(2000);

        action.scrollByAmount(-200, 400).perform();
        Thread.sleep(2000);

//        action.scrollByAmount(200, -300).perform;
    }
}

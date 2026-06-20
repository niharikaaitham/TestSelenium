package webdriverMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsEnabledStudy {
    static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.tutorialspoint.com/selenium/practice/radio-button.php");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        WebElement yesButton = driver.findElement(By.name("tab"));
        boolean buttonStatus = yesButton.isEnabled();
        System.out.println("Yes button Status is " + buttonStatus);
        if (buttonStatus) {
            yesButton.click();
            System.out.println("clicked yes button");
        } else {
            System.out.println("Unable to click yes button");
        }
    }
}

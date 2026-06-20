package popUps;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HiddenDivPopUpMYTrip {
    static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.makemytrip.com/"); //bigbasket.com
        Thread.sleep(5000);
        driver.findElement(By.xpath("//button[text()='ACCEPT']")).click();

        Thread.sleep(5000);
        driver.findElement(By.xpath("//a[contains(text(),'MakeMyTrip India')]")).click();
        Thread.sleep(5000);

        driver.findElement(By.xpath("//a[text()='Search']")).click();

    }
}

package popUps;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HiddenDivPopUp {
    static void main(String[] args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.get("https://www.flipkart.com/");
        Thread.sleep(5000);
        driver.findElement(By.xpath("//span[@class='b3wTlE']")).click();
        Thread.sleep(5000);
        driver.findElement(By.xpath("//input[@name='q']")).sendKeys("iphone 17");
        Thread.sleep(5000);
        driver.findElement(By.xpath("//button[@type='submit']")).click();
    }
}

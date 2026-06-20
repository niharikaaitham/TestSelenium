package iFrame;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class IFrameSwitchWays {
    static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://demoqa.com/frames");
        driver.manage().window().maximize();
        Thread.sleep(2000);
//        driver.switchTo().frame("frame1"); //switch using nameOrId
//        driver.switchTo().frame(0); //switch using index
        driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@id='frame1']"))); //switch using WebElement

        Thread.sleep(2000);
        String frame1Text = driver.findElement(By.xpath("(//h1[text()='This is a sample page'])[1]")).getText();
        System.out.println("Frame1 test is: " + frame1Text);
        driver.close();
    }
}

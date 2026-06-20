package iFrame;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Frame1Switch {
    static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://demoqa.com/frames");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        //switching to inner frame
        driver.switchTo().frame("frame1");
        Thread.sleep(2000);
        String frame1Element = driver.findElement(By.xpath("(//h1[text()='This is a sample page'])[1]")).getText();
        Thread.sleep(2000);
        System.out.println("child frame text is :" + frame1Element);
        driver.switchTo().defaultContent(); //        switching to main page
        String mainPageText = driver.findElement(By.xpath("//h1[text()='Frames']")).getText();
        System.out.println("Main page text is :" + mainPageText);
        driver.close();
    }
}

package iFrame;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NestedFrames {
    static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://demoqa.com/nestedframes");
        Thread.sleep(2000);
        driver.manage().window().maximize();
//        switching focus from main page to parent page
        driver.switchTo().frame("frame1");
        Thread.sleep(2000);
        String frame1Text = driver.findElement(By.xpath("//body[contains(text(),'Parent frame')]")).getText();
        System.out.println("Frame1(Parent Frame) Text is: " + frame1Text);
//        switching focus from parent frame to child frame by using switch by WebElement way
        driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@srcdoc='<p>Child Iframe</p>']")));
        String frame2Text = driver.findElement(By.xpath("//p[text()='Child Iframe']")).getText();
        System.out.println("Frame2(child Frame) Text is: " + frame2Text);
        Thread.sleep(2000);
//        switching from child frame to main page method 1:
//        driver.switchTo().defaultContent();
        //switching from child frame to main page method 2:
        driver.switchTo().parentFrame(); //switches from child to parent
        driver.switchTo().parentFrame(); //switches from parent to main page
        String mainPageText = driver.findElement(By.xpath("//h1[text()='Nested Frames']")).getText();
        System.out.println("Main page text: " + mainPageText);
        driver.quit();
    }
}

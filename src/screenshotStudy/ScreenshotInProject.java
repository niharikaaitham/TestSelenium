package screenshotStudy;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotInProject {
    static void main(String[] args) throws InterruptedException, IOException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.next.co.uk/");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//button[contains(text(),'REJECT NON-ESSENTIAL COOKIES')]")).click();
        driver.manage().window().maximize();
        Thread.sleep(2000);
        String timeStamp = new SimpleDateFormat("yyyy_MM_dd_HH_mm_ss").format(new Date());
        //typecast driver object into textScreenshot Interface(TakeScreenshot screenshot=(TakesScreenshot)driver)
        // Use getScreenshotAs method and store it in OutputType.FILE)
        //src-->temporary location
        //byte b=(byte)a -->upcasting
        //Typecast TakesScreenshot
        TakesScreenshot screenshot = (TakesScreenshot) driver;
        //File is a class,OutputType-->Interface
        File source = screenshot.getScreenshotAs(OutputType.FILE);
        File destination = new File("/Users/sahithmekala/IdeaProjects/TestSelenium2/ScreenshotEvidences//SC1" + timeStamp + ".png");
        System.out.println("Screenshot saved at " + destination);
        FileHandler.copy(source, destination);
        driver.quit();
    }
}

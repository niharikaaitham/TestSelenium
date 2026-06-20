package popUps;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;
import java.util.Set;

public class CBPopup {
    static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://skpatro.github.io/demo/links/");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        driver.findElement(By.name("NewWindow")).click();
        String mainWindow = driver.getWindowHandle();
        System.out.println(mainWindow);
        Set<String> allWindows = driver.getWindowHandles();
        System.out.println(allWindows);

        ArrayList<String> arrayListOfIDs = new ArrayList<>(allWindows);
        String mainWindowID = arrayListOfIDs.get(0);
        String childWindowID = arrayListOfIDs.get(1);
        System.out.println(mainWindow);
        System.out.println(childWindowID);
        driver.switchTo().window(childWindowID); //switched focus to child window
        Thread.sleep(3000);
        driver.manage().window().maximize();
        driver.findElement(By.xpath("//p[text()='Consent']")).click();
        Thread.sleep(1000);
        driver.switchTo().window(mainWindowID);
        Thread.sleep(1000);
        driver.close();
    }
}
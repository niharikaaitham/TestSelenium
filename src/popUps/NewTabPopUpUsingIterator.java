package popUps;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Iterator;
import java.util.Set;

public class NewTabPopUpUsingIterator {
    static void main(String[] args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.get("https://skpatro.github.io/demo/links/");
        driver.manage().window().maximize();
        Thread.sleep(3000);
        driver.findElement(By.name("NewTab")).click();
        Thread.sleep(3000);
//        String mainWindowID=driver.getWindowHandle(); //to get 1 main window ID whose return type is String
//        System.out.println(mainWindowID);

        Set<String> allWindowsIDs = driver.getWindowHandles(); //gets multiple windows ID, return type is set<String>
        System.out.println(allWindowsIDs);

        Iterator<String> it=allWindowsIDs.iterator();
        String mainWindowID=it.next();
        String newTabID=it.next();

        driver.switchTo().window(newTabID);
        System.out.println("New Tab Title is "+driver.getTitle());
        Thread.sleep(2000);
        driver.findElement(By.xpath("//p[text()='Consent']")).click();
        Thread.sleep(2000);
        driver.close();
        driver.switchTo().window(mainWindowID);
        System.out.println("Main window Title is "+driver.getTitle());
        String mainPageText=driver.findElement(By.xpath("//b[text()='[Dummy Controls]']")).getText();
        System.out.println(mainPageText);

    }
}

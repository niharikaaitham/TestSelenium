package popUps;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;
import java.util.Set;

public class ChildBrowserPopUp {
    static void main(String[] args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.get("https://skpatro.github.io/demo/links/");
        driver.manage().window().maximize();
        Thread.sleep(3000);
        driver.findElement(By.name("NewWindow")).click();
        Thread.sleep(3000);
        String mainWindowID=driver.getWindowHandle(); //to get 1 main window ID whose return type is String
        System.out.println(mainWindowID);

        Set<String> allWindowsIDs = driver.getWindowHandles(); //gets multiple windows ID, return type is set<String>
        System.out.println(allWindowsIDs); //Set is interface

        /*to switch the focus, we need main and child window IDs which should be unique and not Null which is supported
        in Set(TreeSet)*/
        ArrayList<String> arrayListOfWindowID=new ArrayList<>(allWindowsIDs); //type cast to use get() to get index wise
        String mainWindowID1=arrayListOfWindowID.get(0); //get window handles converting to array
        String childWindowID1=arrayListOfWindowID.get(1);
        System.out.println("Main Window ID is: "+mainWindowID1);
        System.out.println("Child Window ID is: "+childWindowID1);

        driver.switchTo().window(childWindowID1); //switched focus to child window
        Thread.sleep(3000);
        driver.manage().window().maximize();
        driver.findElement(By.xpath("//p[text()='Consent']")).click(); //clicked on child window consent button
        Thread.sleep(3000);
        driver.close(); //closed child window as current focus is on child window
    }
}

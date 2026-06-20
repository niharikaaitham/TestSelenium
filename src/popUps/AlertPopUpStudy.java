package popUps;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertPopUpStudy {
    static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://demoqa.com/alerts");
        driver.manage().window().maximize();
        Thread.sleep(3000);
        driver.findElement(By.xpath("//button[@id='confirmButton']")).click();
        Alert al = driver.switchTo().alert();

        Thread.sleep(3000);
        al.accept();
//        al.dismiss();
        Thread.sleep(3000);
//        System.out.println(al.getText());

// gets 'NoSuchAlertException as we're trying to get text of an element which has already been accepted and closed.
    }
}

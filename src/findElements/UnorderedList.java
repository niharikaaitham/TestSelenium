package findElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class UnorderedList {
    static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.google.com/");
        Thread.sleep(2000);
        driver.manage().window().maximize();
        driver.findElement(By.xpath("//div[text()='Reject all']")).click();
        Thread.sleep(2000);
        driver.findElement(By.name("q")).sendKeys("Mic");
        Thread.sleep(2000);
        List<WebElement> searchField = driver.findElements(By.xpath("(//ul[@jsname='bw4e9b'])[1]/li"));
        for(WebElement sf:searchField){
            System.out.println(sf.getText());
        }

    }
}

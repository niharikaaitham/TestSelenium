package findElements;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chromium.ChromiumDriver;
import org.openqa.selenium.interactions.Actions;

import java.util.List;

public class RedBus {
    static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.redbus.in/");
        Thread.sleep(3000);
        driver.manage().window().maximize();
driver.findElement(By.xpath("//input[@id='srcinput']")).sendKeys("HYD");
        List<WebElement> searchField = driver.findElements(By.xpath("//div[contains(@class,'commonSuggestion')]"));
        System.out.println("Results are "+searchField.size());

        Actions actions=new Actions(driver);
        for(WebElement sf:searchField){
            Thread.sleep(3000);
            actions.sendKeys(Keys.ARROW_DOWN).perform();
            System.out.println("checking "+sf.getText());
            if(sf.getText().contains("Kukatpally, Hyderabad")) {
                actions.sendKeys(sf, Keys.ENTER).perform();
                break;
            }
        }
    }
}

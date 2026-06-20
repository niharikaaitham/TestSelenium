package findElements;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

import java.util.List;

public class UnorderedListExample {
    static void main(String[] args) throws InterruptedException {
        ChromeOptions options=new ChromeOptions();
        options.addArguments("--disable-notifications");

        Thread.sleep(2000);

        WebDriver driver = new ChromeDriver(options);
        driver.get("https://www.irctc.co.in/nget/train-search");
        Thread.sleep(5000);
        driver.manage().window().maximize();
        driver.findElement(By.xpath("//p[text()='Consent']")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("(//input[@role='searchbox'])[1]")).sendKeys("PUNE");
        Thread.sleep(4000);
//        driver.findElement(By.xpath("//a[@class='fa fa-window-close pull-right loginCloseBtn ng-tns-c25-12']")).click();
//        Thread.sleep(2000);
        List<WebElement> searchField = driver.findElements(By.xpath("//ul[@id='pr_id_1_list']/li"));
//        System.out.println("search results are "+searchField.size());
//        for (WebElement sf : searchField) {
//            System.out.println(sf.getText());
//        }
//        driver.findElement(By.xpath("//span[contains(text(), ' PUNE JN')]")).click();
//        System.out.println("===========================================");
//
        Actions actions=new Actions(driver);
        for(WebElement sf:searchField){
            Thread.sleep(3000);
            actions.sendKeys(Keys.ARROW_DOWN).perform();
            System.out.println("checking "+sf.getText());
            if(sf.getText().contains("LONI - LONI")){
                actions.sendKeys(sf,Keys.ENTER).perform();
                break;
            }
        }
    }
}

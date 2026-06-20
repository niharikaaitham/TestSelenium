package webdriverMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class Test {
    static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://demoapps.qspiders.com/ui/dropdown?sublist=0");
        Thread.sleep(2000);
        driver.manage().window().maximize();
        WebElement countryDropdown = driver.findElement(By.xpath("//select[@id='select3']"));
        Select select = new Select(countryDropdown);
        select.selectByValue("China");
        select.selectByIndex(1);
        select.selectByVisibleText("Germany");

        List<WebElement> allOptions = select.getOptions();

                for(WebElement a:allOptions){
            System.out.println(a.getText());
        }
//            driver.quit();

    }
}

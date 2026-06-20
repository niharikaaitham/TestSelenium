package actionsClassStudy;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ClickMethod {
    static void main(String[] args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.get("https://demo.guru99.com/test/simple_context_menu.html");
        driver.manage().window().maximize();
        Thread.sleep(2000);

        WebElement seleniumButton=driver.findElement(By.xpath("(//a[contains(text(),'Selenium')])[1]"));
//        seleniumButton.click(); //1st method-->click by using webElement method

        Actions action=new Actions(driver);
//        action.moveToElement(seleniumButton); //points mouse at the desired location
        //Performs a single click at the current mouse position or on a specified element.
//        action.click().perform();
//        action.click(seleniumButton).perform();
        action.moveToElement(seleniumButton).click().build().perform();

    }
}

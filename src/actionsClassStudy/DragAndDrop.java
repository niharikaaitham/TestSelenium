package actionsClassStudy;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop {
    static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://demo.guru99.com/test/drag_drop.html");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        WebElement source = driver.findElement(By.xpath("//a[text()=' 5000']"));
        WebElement destination = driver.findElement(By.xpath("(//li[@class='placeholder'])[4]"));
        Actions action=new Actions(driver);
//        action.dragAndDrop(source,destination).perform();
        action.clickAndHold(source).moveToElement(destination).release().build().perform();

    }
}

package dropdownStudy;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class MultipleListStudy {
    static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
        Thread.sleep(2000);
        driver.manage().window().maximize();
        WebElement dayDropdown = driver.findElement(By.cssSelector("select.day"));
        Select select = new Select(dayDropdown);
        select.selectByIndex(1);
        select.selectByVisibleText("02");
        select.selectByValue("03");
        System.out.println(select.isMultiple());

        List<WebElement> allOptions = select.getOptions();
        for (WebElement a : allOptions) {
            System.out.println(a.getText());
        }
    }
}

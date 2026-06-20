package seleniumBasics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverMethods {
    static void main(String[] args) throws InterruptedException {

        WebDriver driver=new ChromeDriver();

        driver.get("https://www.facebook.com/"); //1.get=>To Open App.-accepts String as i/p para.
        Thread.sleep(2000);  // pause the scripts

        driver.manage().window().maximize(); //2.maximize method=>To maximize browser

        driver.navigate().to("https://www.amazon.com/");
        Thread.sleep(2000);

        String title=driver.getTitle(); //3.getTitle=> fetches the title of current web page
        System.out.println(title);

        String url=driver.getCurrentUrl(); //4.getCurrentUrl=>fetches the current url of current web page
        System.out.println(url);

        driver.navigate().back();         //5.forward=>movew forward in browser history
        Thread.sleep(2000);

        driver.navigate().forward(); //6.back=>-Navigates back to the previous page in browser history
        Thread.sleep(2000);

        driver.navigate().refresh(); //7.refresh=>Reloads the current page
        Thread.sleep(2000);

        driver.manage().window().minimize(); //8.minimize method=>To minimize browser
        Thread.sleep(2000);

        driver.close(); //close=>to close current window
        Thread.sleep(2000);

        driver.quit();  // quit=>to close browser
    }
}

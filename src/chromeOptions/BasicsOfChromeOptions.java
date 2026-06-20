package chromeOptions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.ArrayList;

public class BasicsOfChromeOptions {
    static void main(String[] args) {

        ChromeOptions options=new ChromeOptions();
        options.addArguments("incognito");
        options.addArguments("--start-maximized");
//        options.addArguments("headless");
//        options.addArguments("disable-infobars");

        WebDriver driver=new ChromeDriver(options);
        driver.get("https://skpatro.github.io/demo/links/");

        //        ArrayList<String> al=new ArrayList<>();
        //        chromeOptions.addArguments(al);



    }
}

package popUps;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class authenticationPopup {
    static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
//        driver.get("https://the-internet.herokuapp.com/basic_auth");
        driver.get("https://admin:admin@https://the-internet.herokuapp.com/basic_auth");
        Thread.sleep(3000);

    }
}

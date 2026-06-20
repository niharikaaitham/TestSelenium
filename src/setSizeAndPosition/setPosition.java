package setSizeAndPosition;

import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class setPosition {
    static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.vctcpune.com/");
        Thread.sleep(2000);
        Point browserPosition = driver.manage().window().getPosition();
        System.out.println(browserPosition);
        Point point = new Point(100, 200);
        driver.manage().window().setPosition(point);
    }
}

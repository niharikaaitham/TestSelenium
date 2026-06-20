package setSizeAndPosition;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class setSize {
    static void main(String[] args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.get("https://www.vctcpune.com/");
        Thread.sleep(2000);
        Dimension browserSize = driver.manage().window().getSize();
        System.out.println(browserSize); //(1200, 905) -->default
        Dimension dimension=new Dimension(200,300);
        driver.manage().window().setSize(dimension);
    }
}

package webTableReading;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class Eg2 {
    static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        Thread.sleep(2000);
        int numOfRows = driver.findElements(By.xpath("//*[@name='courses']/tbody/tr")).size();
        int numOfCols = driver.findElements(By.xpath("//*[@name='courses']/tbody/tr[1]/th")).size();
//        System.out.println("Number of rows in table are " + numOfRows);
//        System.out.println("Number of columns in table are " + numOfCols);
        System.out.println("=======================================================");
        for (int i = 1; i <= numOfCols; i++) {
            if(i==1){
                String value = driver.findElement(By.xpath("//*[@name='courses']/tbody/tr[1]/th[3]")).getText();
                System.out.println(value);
                continue;
            }
            String value = driver.findElement(By.xpath("//*[@name='courses']/tbody/tr[" + i + "]/td[3]")).getText();
            System.out.print(" " + value + " | ");
        }
        System.out.println();
//        System.out.println("=======================================================");
//
//        List<WebElement> col3 = driver.findElements(By.xpath("//*[@name='courses']/tbody/tr/td[3]"));
//        System.out.println(col3);
//        for(WebElement c:col3){
//            System.out.println(c.getText());
//        }

        driver.close();
    }
}

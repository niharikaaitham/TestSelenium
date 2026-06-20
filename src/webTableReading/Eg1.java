package webTableReading;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class Eg1 {
    static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        Thread.sleep(2000);
        int numOfRows = driver.findElements(By.xpath("//*[@name='courses']/tbody/tr")).size();
        int numOfCols = driver.findElements(By.xpath("//*[@name='courses']/tbody/tr[1]/th")).size();
        System.out.println("Number of rows in table are " + numOfRows);
        System.out.println("Number of columns in table are " + numOfCols);

        String row3Data = driver.findElement(By.xpath("//*[@name='courses']/tbody/tr[9]")).getText();
        System.out.println(" " + row3Data + " | ");
        System.out.println("=======================================================================");
        String col2Data = driver.findElement(By.xpath("//*[@name='courses']/tbody/tr[9]/td[2]")).getText();
        System.out.println(col2Data);
        System.out.println("=======================================================================");
        //1st approach to read whole row
//        for (int i = 1; i <= numOfCols; i++) {
//            String value = driver.findElement(By.xpath("//*[@name='courses']/tbody/tr[9]/td[" + i + "]")).getText();
//            System.out.print(" " + value + " | ");
//        }
//        System.out.println();

        //2nd approach to read whole row
        List<WebElement> row9 = driver.findElements(By.xpath("//*[@name='courses']/tbody/tr[9]/td"));
for(WebElement r:row9) {
    System.out.print(" " + r.getText() + " | ");}

        driver.close();

    }
}

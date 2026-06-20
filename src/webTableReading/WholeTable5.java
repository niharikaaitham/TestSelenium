package webTableReading;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class WholeTable5 {
    static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
        Thread.sleep(2000);
        WebElement table = driver.findElement(By.xpath("//*[@name='BookTable']"));
        List<WebElement> rows = table.findElements(By.tagName("tr"));
        System.out.println("Number of rows are "+rows.size());

        for(WebElement row:rows){
            List<WebElement> cells = row.findElements(By.xpath("td"));
            if(cells.isEmpty()){
                cells=driver.findElements(By.xpath("th"));
            }
            for(WebElement cell:cells){
                System.out.print(cell.getText()+" \t");
            }
            System.out.println();
        }
    }
}

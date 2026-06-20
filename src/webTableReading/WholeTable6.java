package webTableReading;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class WholeTable6 {
    static void main(String[] args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.get("https://testing.qaautomationlabs.com/web-table.php");
        Thread.sleep(2000);
        WebElement table = driver.findElement(By.xpath("//*[@id='dataTable']"));
        List<WebElement> rows = table.findElements(By.tagName("tr"));

        for(WebElement row:rows){
            List<WebElement> cells = row.findElements(By.xpath("//*[@id='dataTable']//td"));
            if(cells.isEmpty()){
                cells=driver.findElements(By.tagName("th"));
            }
            for(WebElement cell:cells){
                System.out.print(cell.getText()+" \t");
            }
            System.out.println();
        }
    }
}

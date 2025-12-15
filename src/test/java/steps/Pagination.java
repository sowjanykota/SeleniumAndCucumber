package steps;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class Pagination {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.seleniumeasy.com/test/table-sort-search-demo.html");
        String target = "Garrett Winters";

        while (true) {
            List<WebElement> rows = driver.findElements(By.xpath("//table[@id='example']/tbody/tr"));

            for (WebElement row : rows) {
                System.out.println(row.getText());
            }
            // FInd Nrxt element
            WebElement ele = driver.findElement(By.xpath(""));
            boolean Diabled= ele.isEnabled();
            // or you can get from attribute
            String classAttar = ele.getAttribute("class");
            if(classAttar.contains("disbales")) {
                break;
            }
            else
                ele.click();

        }
    }
}

package steps;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollExamples {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, 500");
        js.executeScript("window.scrollTo(0, documnet.body.scrollHeight");
        js.executeScript("window.scrollTo(0, 0)");
        //WebElement element = driver.findElement(By.id("id")).se
       // js.executeScript("arguments[0].scrollIntoView(true)", element);
       // driver.findElement(By.)
    }
}

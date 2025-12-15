package steps;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Set;

public class WIndowHandles {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.w3schools.com/jsref/tryit.asp?filename=tryjsref_win_open");
        System.out.println(driver.getTitle());
        driver.switchTo().frame("iframeResult");
        driver.findElement(By.tagName("button")).click();
        String parentWindow = driver.getWindowHandle();
        Set<String> getWindows = driver.getWindowHandles();
        for (String window : getWindows) {
            if(window!= parentWindow) {
                driver.switchTo().window(window);
                System.out.println(driver.getTitle());
            }
        }
        driver.switchTo().window(parentWindow);
        System.out.println(driver.getTitle());
        driver.quit();
    }
}

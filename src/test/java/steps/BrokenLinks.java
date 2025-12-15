package steps;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.net.UrlChecker;

import java.io.IOException;
import java.net.*;
import java.util.List;

public class BrokenLinks {
    public static void main(String[] args) throws URISyntaxException {
        WebDriver driver = new ChromeDriver();
        driver.get("http://www.google.co.in/");
        List<WebElement> list = driver.findElements(By.tagName("a"));
        getBrokenLinks(list);
        driver.close();

    }
    public static void getBrokenLinks(List<WebElement> elements) throws URISyntaxException {
        for (WebElement ele : elements) {
           String urlString = ele.getAttribute("href");
           if(urlString.isEmpty() || urlString == null) {
               System.out.println("Skipping url");
               continue;
           }
           try {
               URL link = new URL(urlString);
               HttpURLConnection connection = (HttpURLConnection)link.openConnection();
               connection.connect();
               int code = connection.getResponseCode();
               if (code >= 400)
               {
                   System.out.println("Broken Link: " + urlString + " Response Code: " + code);
               }
               else
               {
                   System.out.println("Valid Link: " + urlString + " Response Code: " + code);
               }
           } catch (MalformedURLException e) {
               throw new RuntimeException(e);
           } catch (IOException e) {
               throw new RuntimeException(e);
           }
        }
    }
}

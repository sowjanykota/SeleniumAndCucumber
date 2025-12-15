package steps;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;

public class BrokenImages {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("http://www.google.co.in/");

        List<WebElement> images =  driver.findElements(By.tagName("img"));
        brokenImages(images);
        driver.quit();

    }
    public static void brokenImages(List<WebElement> elements) {
        for (WebElement ele : elements) {
            String imagesource = ele.getAttribute("src");
            if(imagesource == null || imagesource.isEmpty()) {
                System.out.println("Skipping those");
                continue;
            }
            try {
                URL url = new URL(imagesource);
                HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                connection.setRequestMethod("HEAD");
                connection.connect();

                int code = connection.getResponseCode();
                if (code >= 400)
                {
                    System.out.println("Broken Image: " + imagesource + " Response Code: " + code);
                }
                else
                {
                    System.out.println("Valid Image: " + imagesource + " Response Code: " + code);
                }

            } catch (MalformedURLException e) {
                throw new RuntimeException(e);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}

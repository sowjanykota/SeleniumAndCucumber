package org.example.utilities;

import org.example.userDesifinedException.ElemnetnptFOund;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RetryUtil {
    public static void retryAction(Runnable action, int retries, int delayInSeconds) throws ElemnetnptFOund {
       // Retry any action passed as a Runnable
        for (int attempt = 1; attempt <= retries; attempt++) {
                try {
                    action.run(); // Try the action
                    return; // Success, exit
                } catch (Exception e) {
                    System.out.println("Attempt " + attempt + " failed: " + e.getMessage());
                    if (attempt == retries) throw new ElemnetnptFOund("ELemnt is not found"); // Last attempt failed → test fails
                    try {
                        Thread.sleep(delayInSeconds * 1000L); // Wait before retry
                    } catch (InterruptedException ex) {
                        ex.printStackTrace();
                    }
                }
            }
        }

    public static void retryAction1(WebDriver driver, Runnable action, int retries, int waitInSeconds) {
        for (int attempt = 1; attempt <= retries; attempt++) {
            try {
                // Use explicit wait before performing action
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));
                wait.until(d -> {
                    action.run(); // Try the action
                    return true;  // Return true if action succeeds
                });
                return; // Success, exit method
            } catch (Exception e) {
                System.out.println("Attempt " + attempt + " failed: " + e.getMessage());
                if (attempt == retries) throw e; // Last attempt → throw exception
            }
        }
    }
}

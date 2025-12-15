package steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class Hooks {
    WebDriver driver = null;

    @Before(value = "@test", order = 1) // runs first
    public void beforeEveryScenario() {
        System.out.println("Setup DB connection");
    }
    @Before(order=2)
    public void openBrowser() {
        System.out.println("Opening browser");
    }
    @After(order=1)
    public void closeBrowser() {
        System.out.println("Closing browser");
    }


    @After(order=2)
    public void cleanupDB() {
        System.out.println("Closing DB connection");
    }

    @After
//    no order runs last
    public void takeScreenshot(Scenario scenario) {
        if (scenario.isFailed()) {
            TakesScreenshot screenshot = (TakesScreenshot) driver;
            
            System.out.println("Scenario failed! Taking screenshot...");
        }
    }

}

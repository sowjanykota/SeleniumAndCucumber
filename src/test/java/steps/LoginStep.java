package steps;

import io.cucumber.java.en.*;
import org.example.userDesifinedException.ElemnetnptFOund;
import org.example.utilities.RetryUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class LoginStep {
//    @Given("User is on HRMLogin page {string}")
//    public void Login(String url) {
//        System.out.println("url is "+ url);
//    }
//    @When("User enters username as {string} and password as {string}")
//    public void enterCredenatils(String username, String password) {
//        System.out.println("User name is. " + username + "  password is " + password);
//    }
//
//    @Then("User should be able to login successfully and new page open")
//    public void loginSuccess() {
//        System.out.println("Login Successful");
//    }
    WebDriver driver = null;
    @Given("^I am on Facebook Login Page$")

    public void goToFacebook() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
        driver.get("https://www.facebook.com/");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));
        wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.id("is"))));
        Wait<WebDriver> flunetWait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(10))
                .pollingEvery(Duration.ofSeconds(2))
                .ignoring(NoSuchElementException.class)
                .ignoring(Exception.class)
                .withMessage("Element not fount");
        flunetWait.until(d -> {
            driver.findElement(By.id("id")).isDisplayed();
            return true;
        });

    }

    @When("^I enter username as '(.*)'$")
    public void enterUsername(String arg1) throws InterruptedException {
        driver.findElement(By.id("email")).sendKeys(arg1);
    }
    @When("^I enter password as1 '(.*)'$")
    public void enterPassword(String arg1) throws ElemnetnptFOund {
        RetryUtil.retryAction(() -> {
            driver.findElement(By.id("pass")).sendKeys(arg1);
        }, 3, 1);
        RetryUtil.retryAction1(driver, () -> {
            driver.findElement(By.id("pass")).sendKeys(arg1);
            }, 3, 1);


        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(By.name("login")));

        driver.findElement(By.name("login")).click();
    }

    @Then("^Login should fail$")
    public void checkFail() {
        if(driver.getCurrentUrl().equalsIgnoreCase(
                "https://www.facebook.com/login.php?login_attempt=1&lwv=110")){
            System.out.println("Test1 Pass");
        } else {
            System.out.println("Test1 Failed");
        }
        driver.close();
    }
    @But("^Relogin option should be available$")
    public void checkRelogin() {
        if(driver.getCurrentUrl().equalsIgnoreCase(
                "https://www.facebook.com/login.php?login_attempt=1&lwv=110")){
            System.out.println("Test2 Pass");
        } else {
            System.out.println("Test2 Failed");
        }
        driver.close();
    }

    @When("^I Enter the username as '(.*)' and password as '(.*)'$")
    public void exmaplescheck(String username, String password) {
        driver.findElement(By.id("email")).sendKeys(username);
        driver.findElement(By.id("pass")).sendKeys(password);
        driver.findElement(By.name("login")).click();
    }
    @Then("^Verify the error message '(.*)'$")
    public void verifyError(String errorMessage) {
        //System.out.println(driver.findElement(By.xpath("//div[@id='email_container']/following-sibling::div[contains(@class, 'clearfix')]/div[2]")).getText());
        System.out.println(errorMessage);
        driver.close();
    }

}

package stepdefs;

import drivers.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterSuite;
import pages.LoginPage;
import io.cucumber.java.en.*;
import org.testng.Assert;

import java.awt.*;
import java.io.File;
import java.io.IOException;

public class LoginSteps {
    WebDriver driver;
    LoginPage loginPage;

       @Given("user is on login page")
    public void user_is_on_login_page() {
         driver = DriverFactory.getWebDriver();
        driver.get("https://practicetestautomation.com/practice-test-login/");
        loginPage = new LoginPage(driver);
    }

    @When("user enters valid credentials")
    public void user_enters_valid_credentials() {
        loginPage.login("student", "Password123");
    }

    @Then("user is redirected to dashboard")
    public void user_is_redirected_to_dashboard() throws IOException {
        String actualMessage = loginPage.successText;
        Assert.assertEquals(actualMessage, "Logged In Successfully");
        driver.quit();

       //Desktop.getDesktop().browse(new File("target/ExtentReport.html").toURI());
       /* File report = new File("target/ExtentReport.html");
        if (report.exists()) {
            Desktop.getDesktop().browse(report.toURI());
        } else {
            System.out.println("Extent report not found: " + report.getAbsolutePath());
        }

        */
    }
    }
package stepdefinition;

import java.time.Duration;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utilities.Driver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class Login {
	 @Given("User navigates to Login page")
	    public void user_navigates_to_login_page() {
		 Driver.getDriver().get("https://tutorialsninja.com/demo/index.php?route=account/login");
	       // System.out.println("User navigated to Login page");
	    }

	    @When("User enters valid email address {string}")
	    public void user_enters_valid_email_address(String email) {
	    	 WebElement emailField = Driver.getDriver().findElement(By.id("input-email"));
	         emailField.clear();
	         emailField.sendKeys(email);
	       // System.out.println("User entered valid email address: " + email);
	    }

	    @When("User enters valid password {string}")
	    public void user_enters_valid_password(String password) {
	    	 WebElement passwordField = Driver.getDriver().findElement(By.id("input-password"));
	         passwordField.clear();
	         passwordField.sendKeys(password);
	       // System.out.println("User entered valid password: " + password);
	    }

	    @When("User clicks on Login button")
	    public void user_clicks_on_login_button() {
	    	 Driver.getDriver().findElement(By.cssSelector("input[value='Login']")).click();
	       // System.out.println("User clicked on Login button");
	    }

	    @Then("User should login successfully")
	    public void user_should_login_successfully() {
	    	WebDriverWait wait = new WebDriverWait(Driver.getDriver(), Duration.ofSeconds(10));
	    	wait.until(ExpectedConditions.urlContains("account/account"));
	    	Assert.assertTrue("Login did not redirect to account page",
	        Driver.getDriver().getCurrentUrl().contains("account/account"));
	        //System.out.println("User logged in successfully");
	    }

	    @When("User enters invalid email address {string}")
	    public void user_enters_invalid_email_address(String email) {
	    	user_enters_valid_email_address(email); // same action, reused
	       // System.out.println("User entered invalid email address: " + email);
	    }

	    @When("User enters invalid password {string}")
	    public void user_enters_invalid_password(String password) {
	    	user_enters_valid_password(password); // same action, reused
	       // System.out.println("User entered invalid password: " + password);
	    }

	    @Then("User login should get a proper warning message")
	    public void user_login_should_get_a_proper_warning_message() {
	    	WebDriverWait wait = new WebDriverWait(Driver.getDriver(), Duration.ofSeconds(10));
	    	WebElement warning = wait.until(
	    	    ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".alert-danger"))
	    	);
	        Assert.assertTrue("Warning message not displayed", warning.isDisplayed());
	       // System.out.println("Warning message displayed");
	    }

	    @Then("User should get a proper warning message")
	    public void user_should_get_a_proper_warning_message() {
	    	WebDriverWait wait = new WebDriverWait(Driver.getDriver(), Duration.ofSeconds(10));
	    	WebElement warning = Driver.getDriver().findElement(By.cssSelector(".alert-danger"));
	        Assert.assertTrue("Warning message not displayed", warning.isDisplayed());
	       // System.out.println("Proper warning message displayed");
	    }

	    @When("User does not enter any credentials")
	    public void user_does_not_enter_any_credentials() {
	    	// intentionally leave both fields blank
	       // System.out.println("User did not enter any credentials");
	    }
}

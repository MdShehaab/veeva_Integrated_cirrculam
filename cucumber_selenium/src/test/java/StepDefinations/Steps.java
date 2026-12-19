package StepDefinations;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import PageObjects.testLoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Steps  {
	public WebDriver driver;
	public testLoginPage tp;

	@Given("open the driver")
	public void open_the_driver() {
	   driver = new ChromeDriver();
	   tp = new testLoginPage(driver);
	}

	@When("User opens the url {string}")
	public void user_opens_the_url(String url) {
	   driver.get(url);
	   driver.manage().window().maximize();
	   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}

	@Then("giving username as {string} and password as {string}")
	public void giving_username_as_and_password_as(String uName, String Pwd) {
	    tp.setUserName(uName);
	    tp.setPassword(Pwd);
	}

	@Then("click login")
	public void click_login() {
	    tp.clickSubmit();
	}

}

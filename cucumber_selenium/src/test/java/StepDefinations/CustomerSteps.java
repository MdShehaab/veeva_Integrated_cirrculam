package StepDefinations;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import PageObjects.AdminLoginCust;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CustomerSteps {
	public WebDriver driver;
	public AdminLoginCust al;
	
	@Given("open the browser")
	public void open_the_browser() {
	    driver = new ChromeDriver();
	    driver.manage().window().maximize();
	    al = new AdminLoginCust(driver);
	}

	@When("search the url and opens it {string}")
	public void search_the_url_and_opens_it(String url) {
	    driver.get(url);
	}

	@Then("user provides email as {string} and password as {string}")
	public void user_provides_email_as_and_password_as(String email, String pass) {
	   al.setEmail(email);
	   al.setPassword(pass);
	}

	@Then("click the login")
	public void click_the_login() {
	    al.clickLogin();
	}

}

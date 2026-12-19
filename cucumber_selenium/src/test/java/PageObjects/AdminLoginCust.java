package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AdminLoginCust extends BasePage {

	public AdminLoginCust(WebDriver driver) {
		super(driver);
	}

	@FindBy(id = "Email") WebElement txtEmail;
	@FindBy(id = "Password") WebElement txtPwd;
	@FindBy(xpath = "//button[normalize-space()='Log in']") WebElement btnLogin;
	
	public void setEmail(String Email) {
		txtEmail.clear();
		txtEmail.sendKeys(Email);
	}
	public void setPassword(String pwd) {
		txtPwd.clear();
		txtPwd.sendKeys(pwd);
	}
	public void clickLogin() {
		btnLogin.click();
	}
}

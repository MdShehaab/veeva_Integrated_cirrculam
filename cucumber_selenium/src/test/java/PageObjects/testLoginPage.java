package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class testLoginPage extends BasePage{

	public testLoginPage(WebDriver driver) {
		super(driver);
	}
	@FindBy(id = "username") WebElement txtUser;
	@FindBy(id = "password") WebElement txtPwd;
	@FindBy(className = "btn") WebElement btnSubmit;
	
	public void setUserName(String name) {
		txtUser.sendKeys(name);
	}
	public void setPassword(String pwd) {
		txtPwd.sendKeys(pwd);
	}
	public void clickSubmit() {
		btnSubmit.click();
	}
}

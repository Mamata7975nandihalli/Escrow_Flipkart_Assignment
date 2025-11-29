package pom;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import generic.FileLib;

public class LoginPage {
	@FindBy(id = "Email")
	private WebElement emailtxt;

	@FindBy(id = "Password")
	private WebElement passwordtxt;

	@FindBy(className = "login-button")
	private WebElement loginBtn;

	public LoginPage(WebDriver driver) {

		PageFactory.initElements(driver, this);
	}

	public void setLogin(String userName, String password) throws IOException {

		emailtxt.sendKeys(userName);
		passwordtxt.sendKeys(password);
		loginBtn.click();
	}

}

package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {
	public LoginPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(name = "username")
	private WebElement usernameField;
	@FindBy(name = "password")
	private WebElement passwordField;
	@FindBy(xpath = "//button[@type='submit']")
	private WebElement loginButton;

	public DashboardPage loginAs(String username, String password) {
		typeText(usernameField, username); // uses BasePage helper
		typeText(passwordField, password);
		clickWhenReady(loginButton);
		return new DashboardPage(driver);
	}
	public boolean isLoginPagePresent() {
		try {
			// Reuse BasePage's helper to wait until the username field is visible
			return isVisible(usernameField);
		} catch (Exception e) {
			return false;
		}
	}
}

package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class UserDropdownMenu extends BasePage {

	public UserDropdownMenu(WebDriver driver) {
		super(driver);
	}

	// The top-right button (shows user's name or profile)
	@FindBy(xpath = "//img[contains(@class, 'oxd-userdropdown-img')]")
	private WebElement userMenuButton;

	// The logout link that appears after clicking the user dropdown
	@FindBy(xpath = "//a[text()='Logout']")
	private WebElement logoutLink;

	// Opens the dropdown
	public void openUserMenu() {
		clickWhenReady(userMenuButton);
	}

	// Clicks logout and returns LoginPage
	public LoginPage logout() {
		openUserMenu();
		clickWhenReady(logoutLink);
		return new LoginPage(driver);
	}
}

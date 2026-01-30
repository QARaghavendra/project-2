package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AdminPage extends BasePage {

	public AdminPage(WebDriver driver) {
		super(driver);
	}

	// Identify header text (appears at top of Admin page)
	@FindBy(xpath = "//h5[text()='System Users']")
	private WebElement systemUsersHeader;

	// Verify that the Admin page is displayed
	public boolean isAdminPageDisplayed() {
		return isVisible(systemUsersHeader); // uses BasePage helper
	}

}

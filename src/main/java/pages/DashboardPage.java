package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class DashboardPage extends BasePage {

	// Constructor: uses BasePage’s driver, wait, and PageFactory setup
	public DashboardPage(WebDriver driver) {
		super(driver); // calls BasePage constructor
	}

	// Locators
	@FindBy(xpath = "//h6[text()='Dashboard']")
	private WebElement dashboardHeader;

	@FindBy(xpath = "//span[text()='Admin']")
	private WebElement adminMenu;

	@FindBy(xpath = "//span[text()='PIM']")
	private WebElement pimMenu;

	// Verify that Dashboard page is displayed
	public boolean isDashboardDisplayed() {
		return isVisible(dashboardHeader); // uses BasePage’s reusable helper
	}

	// Navigate to Admin page and return its Page Object
	public AdminPage goToAdmin() {
		clickWhenReady(adminMenu); // BasePage helper for waits
		return new AdminPage(driver); // open AdminPage class
	}
	//AdminPage ap=new AdminPage(driver)
	String s=new String ("abd");

	// Navigate to PIM page and return its Page Object
	public PIMPage goToPIM() {
		clickWhenReady(pimMenu); // BasePage helper
		return new PIMPage(driver); // open PIMPage class
	}
}

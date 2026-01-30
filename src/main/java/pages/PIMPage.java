package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class PIMPage extends BasePage {

	public PIMPage(WebDriver driver) {
		super(driver);
	}

	// The PIM page usually shows "Employee Information" at the top
	@FindBy(xpath = "//h6[text()='PIM' or text()='Employee Information']")
	private WebElement pimHeader;

	// Verify the PIM page is displayed
	public boolean isPIMPageDisplayed() {
		return isVisible(pimHeader); // BasePage helper method
	}

}

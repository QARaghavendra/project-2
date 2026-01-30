package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {

	protected final WebDriver driver;
	protected final WebDriverWait wait;

	public BasePage(WebDriver driver) {
		this.driver = driver;  //store driver
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10)); //create wait
		PageFactory.initElements(driver, this); // init @FindBy
	}

	// Reusable methods all pages can use
	protected void clickWhenReady(WebElement element) {
		wait.until(ExpectedConditions.elementToBeClickable(element)).click();
	}

	protected void typeText(WebElement element, String text) {
		wait.until(ExpectedConditions.visibilityOf(element));
		element.clear();
		element.sendKeys(text);
	}

	protected boolean isVisible(WebElement element) {
		try {
			wait.until(ExpectedConditions.visibilityOf(element));
			return true;
		} catch (Exception e) {
			return false;
		}
	}

}

package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.AdminPage;
import pages.DashboardPage;
import pages.LoginPage;
import pages.PIMPage;
import pages.UserDropdownMenu;

public class EndToEndTests extends BaseTest {

	@Test
	public void loginNavigateLogout() {
		// Login
		LoginPage login = new LoginPage(driver);
		login.loginAs("Admin", "admin123"); // uses LoginPage methods
		System.out.println("Login to admin page");
		// Verify if dashboard is visible
		DashboardPage dashboard = new DashboardPage(driver);
		Assert.assertTrue(dashboard.isDashboardDisplayed(), "Dashboard not visible after login");
		System.out.println("Verify if dashboard is visible");
		// Go to Admin and verify
		AdminPage admin = dashboard.goToAdmin();
		Assert.assertTrue(admin.isAdminPageDisplayed(), "Admin page not displayed");
		System.out.println("Go to Admin and verify");
		// Return to dashboard
		driver.navigate().back();
		dashboard = new DashboardPage(driver);
		System.out.println(" Return to dashboard");
		// Go to PIM and verify
		PIMPage pim = dashboard.goToPIM();
		Assert.assertTrue(pim.isPIMPageDisplayed(), "PIM page not displayed");
		System.out.println("Go to PIM and verify");
		// Logout using top-right user dropdown
		UserDropdownMenu userMenu = new UserDropdownMenu(driver);
		userMenu.logout();
		System.out.println("Logout using top-right user dropdown");
		// Verify returned to login page
		LoginPage loginPage = new LoginPage(driver);
		Assert.assertTrue(loginPage.isLoginPagePresent(), "Login page not visible after logout");
		System.out.println("Verify returned to login page");
	}
}

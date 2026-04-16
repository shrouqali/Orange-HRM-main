package Tests;

import com.Pages.AdminPage;
import com.Pages.DashboardPage;
import com.Pages.loginPage;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void testValidLogin() {
        loginPage login = new loginPage(driver);
        login.navigateToUrl();
        login.login("Admin", "admin123");
        DashboardPage dashboard = new DashboardPage(driver);
        dashboard.clickAdmin();
        AdminPage admin = new AdminPage(driver);
        int beforeCount = admin.getRecordsFoundCount();
        String newUsername = "user_" + System.currentTimeMillis();
        admin.clickAdd();
        admin.fillUserData(newUsername, "Admin", "Jobin Mathew Sam", "Enabled", "Password123", "Password123");
        admin.clickSave();
        assert admin.isSuccessMessageDisplayed() : "Success message not displayed!";
        dashboard.clickAdmin();
        int afterCount = admin.getRecordsFoundCount();
        assert afterCount == beforeCount + 1 : "Record count did not increase by 1!";
        admin.searchByUsername(newUsername);
        assert admin.isUserPresentInTable(newUsername) : "New user not found in table!";
        admin.deleteUserByUsername(newUsername);
        dashboard.clickAdmin();
        int afterDeleteCount = admin.getRecordsFoundCount();
        assert afterDeleteCount == beforeCount : "Record count did not decrease by 1 after deletion!";
    }

    @Test
    public void testNoRecordsFoundDisplayed() {
        loginPage login = new loginPage(driver);
        login.navigateToUrl();
        login.login("Admin", "admin123");
        DashboardPage dashboard = new DashboardPage(driver);
        dashboard.clickAdmin();
        AdminPage admin = new AdminPage(driver);
        assert admin.isNoRecordsFoundDisplayed() : "'No Records Found' message was not displayed when expected!";
    }
}

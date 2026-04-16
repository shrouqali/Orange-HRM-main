package com.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class AdminPage extends BasePage {

    public AdminPage(WebDriver driver) {
        super(driver);
    }

    By recordsFound = By.xpath("//span[contains(text(),'Record Found') or contains(text(),'Records Found')]");
    By noRecordsFound = By.xpath("//*[contains(text(),'No Records Found')]");
    By noRecordsFoundCell = By.xpath("//div[contains(@class,'oxd-table-body')]//div[contains(text(),'No Records Found')]");
    By addButton = By.xpath("//div[@class='orangehrm-header-container']//button");
    By usernameInput = By.xpath("//label[text()='Username']/following::input");
    By userRoleDiv = By.xpath("//label[text()='User Role']/following::div[@class='oxd-select-wrapper']");
    By employeeNameInput = By.xpath("//input[@placeholder='Type for hints...']");
    By statusDiv = By.xpath("//label[text()='Status']/following::div[@class='oxd-select-wrapper']");
    By saveButton = By.xpath("//button[@type='submit']");
    By usernameFilter = By.xpath("(//input[@class='oxd-input oxd-input--active'])[1]");
    By searchButton = By.xpath("//button[@type='submit']");
    By passwordInput = By.xpath("//label[text()='Password']/following::input");
    By confirmPasswordInput = By.xpath("//label[text()='Confirm Password']/following::input");
    By employeeDropdownOption = By.xpath("//div[@role='listbox']//span");
    By successToast = By.xpath("//div[contains(@class,'oxd-toast') and contains(.,'Success')]");
    By searchUsernameInput = By.xpath("//label[text()='Username']/../following-sibling::div//input");
    By tableRows = By.xpath("//div[@class='oxd-table-body']/div");

    public String getRecordsFound() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.urlContains("admin"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(recordsFound));
        String text = driver.findElement(recordsFound).getText();
        return text.replaceAll("\\D+", "");
    }

    public void clickAdd() {
        driver.findElement(addButton).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameInput));
    }

    public void selectEmployeeFromDropdown(String empName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.findElement(employeeNameInput).sendKeys(empName);
        wait.until(ExpectedConditions.visibilityOfElementLocated(employeeDropdownOption));
        driver.findElement(employeeDropdownOption).click();
    }

    public void fillUserData(String username, String role, String empName, String status, String password, String confirmPassword) {
        driver.findElement(usernameInput).sendKeys(username);
        driver.findElement(userRoleDiv).click();
        driver.findElement(By.xpath("//div[@class='oxd-select-option']//span[text()='" + role + "']")).click();
        selectEmployeeFromDropdown(empName);
        driver.findElement(statusDiv).click();
        driver.findElement(By.xpath("//div[@class='oxd-select-option']//span[text()='" + status + "']")).click();
        driver.findElement(passwordInput).sendKeys(password);
        driver.findElement(confirmPasswordInput).sendKeys(confirmPassword);
    }

    public void clickSave() {
        driver.findElement(saveButton).click();
    }

    public void searchByUsername(String username) {
        WebElement searchInput = driver.findElement(searchUsernameInput);
        searchInput.clear();
        searchInput.sendKeys(username);
        driver.findElement(searchButton).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".oxd-table-body")));
    }

    public boolean isSuccessMessageDisplayed() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(successToast)).isDisplayed();
    }

    public int getRecordsFoundCount() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".oxd-table-body")));
        List<WebElement> rows = driver.findElements(By.cssSelector(".oxd-table-body .oxd-table-card"));
        return rows.size();
    }

    public boolean isUserPresentInTable(String username) {
        List<WebElement> noRecords = driver.findElements(noRecordsFoundCell);
        if (!noRecords.isEmpty() && noRecords.get(0).isDisplayed()) {
            return false;
        }
        List<WebElement> rows = driver.findElements(tableRows);
        for (WebElement row : rows) {
            if (row.getText().contains(username)) {
                return true;
            }
        }
        return false;
    }

    public void deleteUserByUsername(String username) {
        searchByUsername(username);
        List<WebElement> rows = driver.findElements(By.cssSelector(".oxd-table-body .oxd-table-card"));
        for (WebElement row : rows) {
            if (row.getText().contains(username)) {
                WebElement deleteBtn = row.findElement(By.cssSelector(".oxd-table-cell-actions button[title='Delete'], .oxd-table-cell-actions .oxd-icon.bi-trash"));
                deleteBtn.click();
                break;
            }
        }
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        By confirmDeleteBtn = By.xpath("//button[contains(translate(normalize-space(.), 'YES, DELETE', 'yes, delete'), 'yes, delete') or contains(@class,'oxd-button--label-danger')]");
        WebElement confirmBtn = wait.until(ExpectedConditions.elementToBeClickable(confirmDeleteBtn));
        confirmBtn.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(successToast));
    }

    public boolean isNoRecordsFoundDisplayed() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        List<WebElement> noRecords = driver.findElements(noRecordsFoundCell);
        return !noRecords.isEmpty() && noRecords.get(0).isDisplayed();
    }
}

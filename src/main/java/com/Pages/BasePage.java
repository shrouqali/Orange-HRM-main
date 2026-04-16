package com.Pages;

import org.openqa.selenium.WebDriver;

public class BasePage {
    protected WebDriver driver;

    public BasePage(WebDriver driver) {
        this.driver = driver;
    }

    String url = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";

    public void navigateToUrl() {
        driver.get(url);
    }
}

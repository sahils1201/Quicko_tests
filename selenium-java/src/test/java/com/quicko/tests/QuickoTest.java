package com.quicko.tests;

import com.quicko.base.BaseTest;
import com.quicko.pages.HomePage;
import com.quicko.pages.LoginPage;
import com.quicko.pages.RegisterPage;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class QuickoTest extends BaseTest {

    @Test(description = "TC01 - Verify Home Page Loads")
    public void verifyHomePageLoads() {
        HomePage homePage = new HomePage(driver, wait);
        homePage.open(baseUrl);

        Assert.assertTrue(homePage.isLogoDisplayed(), "Logo should be displayed on home page");
        Assert.assertTrue(homePage.isBannerDisplayed(), "Banner should be displayed on home page");
    }

    @Test(description = "TC02 - Verify Login Navigation")
    public void verifyLoginNavigation() {
        HomePage homePage = new HomePage(driver, wait);
        LoginPage loginPage = new LoginPage(driver, wait);

        homePage.open(baseUrl);
        homePage.clickLogin();

        wait.until(ExpectedConditions.urlContains("/login"));

        Assert.assertTrue(driver.getCurrentUrl().contains("/login"), "URL should contain /login");
        Assert.assertTrue(loginPage.isEmailFieldVisible(), "Email field should be visible");
        Assert.assertTrue(loginPage.isPasswordFieldVisible(), "Password field should be visible");
    }

    @Test(description = "TC03 - Verify Cart Panel")
    public void verifyCartPanel() {
        HomePage homePage = new HomePage(driver, wait);

        homePage.open(baseUrl);
        homePage.clickMyCart();

        Assert.assertTrue(homePage.isCartHeadingDisplayed(), "Cart heading should be visible");
    }

    @Test(description = "TC04 - Verify Register Navigation")
    public void verifyRegisterNavigation() {
        LoginPage loginPage = new LoginPage(driver, wait);
        RegisterPage registerPage = new RegisterPage(driver, wait);

        loginPage.open(baseUrl);
        loginPage.clickRegister();

        wait.until(ExpectedConditions.urlContains("/register"));

        Assert.assertTrue(driver.getCurrentUrl().contains("/register"), "URL should contain /register");
        Assert.assertTrue(registerPage.isNameFieldVisible(), "Name field should be visible");
        Assert.assertTrue(registerPage.isEmailFieldVisible(), "Email field should be visible");
    }

    @Test(description = "TC05 - Verify Search Navigation")
    public void verifySearchNavigation() {
        HomePage homePage = new HomePage(driver, wait);

        homePage.open(baseUrl);
        homePage.clickSearchArea();

        wait.until(ExpectedConditions.urlContains("/search"));

        Assert.assertTrue(driver.getCurrentUrl().contains("/search"), "URL should contain /search");
        Assert.assertTrue(homePage.isSearchInputDisplayed(), "Search input should be visible");
    }

    @Test(description = "TC06 - Verify Login Validation")
    public void verifyLoginValidation() {
        LoginPage loginPage = new LoginPage(driver, wait);

        loginPage.open(baseUrl);

        Assert.assertEquals(loginPage.getEmailValue(), "", "Email field should be empty");
        Assert.assertEquals(loginPage.getPasswordValue(), "", "Password field should be empty");
        Assert.assertTrue(loginPage.isLoginButtonDisabled(), "Login button should be disabled when fields are empty");
    }
}

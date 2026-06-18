package com.quicko.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

    private static final By EMAIL_FIELD = By.id("email");
    private static final By PASSWORD_FIELD = By.id("password");
    private static final By LOGIN_BUTTON = By.xpath("//form//button[text()='Login']");
    private static final By REGISTER_LINK = By.linkText("Register");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public LoginPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void open(String baseUrl) {
        driver.get(baseUrl + "/login");
    }

    public boolean isEmailFieldVisible() {
        WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(EMAIL_FIELD));
        return emailField.isDisplayed();
    }

    public boolean isPasswordFieldVisible() {
        WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(PASSWORD_FIELD));
        return passwordField.isDisplayed();
    }

    public void clickRegister() {
        WebElement registerLink = wait.until(ExpectedConditions.elementToBeClickable(REGISTER_LINK));
        registerLink.click();
    }

    public String getEmailValue() {
        WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(EMAIL_FIELD));
        return emailField.getAttribute("value");
    }

    public String getPasswordValue() {
        WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(PASSWORD_FIELD));
        return passwordField.getAttribute("value");
    }

    public boolean isLoginButtonDisabled() {
        WebElement loginButton = wait.until(ExpectedConditions.presenceOfElementLocated(LOGIN_BUTTON));
        return !loginButton.isEnabled();
    }
}

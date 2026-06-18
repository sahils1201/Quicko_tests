package com.quicko.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RegisterPage {

    private static final By NAME_FIELD = By.id("name");
    private static final By EMAIL_FIELD = By.id("email");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public RegisterPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public boolean isNameFieldVisible() {
        WebElement nameField = wait.until(ExpectedConditions.visibilityOfElementLocated(NAME_FIELD));
        return nameField.isDisplayed();
    }

    public boolean isEmailFieldVisible() {
        WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(EMAIL_FIELD));
        return emailField.isDisplayed();
    }
}

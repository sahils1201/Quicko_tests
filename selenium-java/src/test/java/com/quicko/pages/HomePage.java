package com.quicko.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

    private static final By LOGO = By.cssSelector("img[alt='logo']");
    private static final By BANNER = By.cssSelector("img[alt='banner']");
    private static final By LOGIN_BUTTON = By.xpath("//button[text()='Login']");
    private static final By MY_CART_BUTTON = By.xpath("//button[contains(.,'My Cart')]");
    private static final By CART_HEADING = By.xpath("//h2[text()='Cart']");
    private static final By SEARCH_AREA = By.xpath(
            "//div[contains(@class,'group')]//div[contains(@class,'flex items-center')]"
    );
    private static final By SEARCH_INPUT = By.cssSelector("input[placeholder='Search for atta dal and more.']");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public HomePage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void open(String baseUrl) {
        driver.get(baseUrl);
    }

    public boolean isLogoDisplayed() {
        WebElement logo = wait.until(ExpectedConditions.visibilityOfElementLocated(LOGO));
        return logo.isDisplayed();
    }

    public boolean isBannerDisplayed() {
        WebElement banner = wait.until(ExpectedConditions.visibilityOfElementLocated(BANNER));
        return banner.isDisplayed();
    }

    public void clickLogin() {
        WebElement loginButton = wait.until(ExpectedConditions.elementToBeClickable(LOGIN_BUTTON));
        loginButton.click();
    }

    public void clickMyCart() {
        WebElement cartButton = wait.until(ExpectedConditions.elementToBeClickable(MY_CART_BUTTON));
        cartButton.click();
    }

    public boolean isCartHeadingDisplayed() {
        WebElement cartHeading = wait.until(ExpectedConditions.visibilityOfElementLocated(CART_HEADING));
        return cartHeading.isDisplayed();
    }

    public void clickSearchArea() {
        WebElement searchArea = wait.until(ExpectedConditions.elementToBeClickable(SEARCH_AREA));
        searchArea.click();
    }

    public boolean isSearchInputDisplayed() {
        WebElement searchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(SEARCH_INPUT));
        return searchInput.isDisplayed();
    }
}

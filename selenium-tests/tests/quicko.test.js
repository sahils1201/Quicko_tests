const assert = require('assert');
const { By, until } = require('selenium-webdriver');
const config = require('../config');
const { createDriver, clearSession, waitForUrl } = require('../helpers/driver');

describe('Quicko Selenium Tests', function () {
  let driver;

  before(async function () {
    driver = await createDriver();
  });

  after(async function () {
    if (driver) {
      await driver.quit();
    }
  });

  beforeEach(async function () {
    await clearSession(driver);
  });

  it('1. Home page loads with logo and banner', async function () {
    await driver.get(config.baseUrl);

    const logo = await driver.wait(
      until.elementLocated(By.css('img[alt="logo"]')),
      10000
    );
    const banner = await driver.wait(
      until.elementLocated(By.css('img[alt="banner"]')),
      10000
    );

    assert.ok(await logo.isDisplayed(), 'Logo should be visible');
    assert.ok(await banner.isDisplayed(), 'Banner should be visible');
  });

  it('2. Login button navigates to login page', async function () {
    await driver.get(config.baseUrl);

    const loginButton = await driver.wait(
      until.elementLocated(By.xpath('//button[text()="Login"]')),
      10000
    );
    await loginButton.click();

    await waitForUrl(driver, '/login');

    const emailField = await driver.wait(
      until.elementLocated(By.id('email')),
      10000
    );
    const passwordField = await driver.findElement(By.id('password'));

    assert.ok(await emailField.isDisplayed(), 'Email field should be visible');
    assert.ok(await passwordField.isDisplayed(), 'Password field should be visible');
  });

  it('3. My Cart button opens cart panel', async function () {
    await driver.get(config.baseUrl);

    const cartButton = await driver.wait(
      until.elementLocated(By.xpath('//button[contains(.,"My Cart")]')),
      10000
    );
    await cartButton.click();

    const cartHeading = await driver.wait(
      until.elementLocated(By.xpath('//h2[text()="Cart"]')),
      10000
    );

    assert.ok(await cartHeading.isDisplayed(), 'Cart panel should be visible');
  });

  it('4. Register link navigates to register page', async function () {
    await driver.get(`${config.baseUrl}/login`);

    const registerLink = await driver.wait(
      until.elementLocated(By.linkText('Register')),
      10000
    );
    await registerLink.click();

    await waitForUrl(driver, '/register');

    const nameField = await driver.wait(
      until.elementLocated(By.id('name')),
      10000
    );
    const emailField = await driver.findElement(By.id('email'));

    assert.ok(await nameField.isDisplayed(), 'Name field should be visible');
    assert.ok(await emailField.isDisplayed(), 'Email field should be visible');
  });

  it('5. Search bar opens search page', async function () {
    await driver.get(config.baseUrl);

    const searchArea = await driver.wait(
      until.elementLocated(
        By.xpath("//div[contains(@class,'group')]//div[contains(@class,'flex items-center')]")
      ),
      10000
    );
    await searchArea.click();

    await waitForUrl(driver, '/search');

    const searchInput = await driver.wait(
      until.elementLocated(By.css('input[placeholder="Search for atta dal and more."]')),
      10000
    );

    assert.ok(await searchInput.isDisplayed(), 'Search input should be visible');
  });

  it('6. Login button is disabled when fields are empty', async function () {
    await driver.get(`${config.baseUrl}/login`);

    const loginButton = await driver.wait(
      until.elementLocated(By.xpath('//form//button[text()="Login"]')),
      10000
    );

    const emailValue = await driver.findElement(By.id('email')).getAttribute('value');
    const passwordValue = await driver.findElement(By.id('password')).getAttribute('value');

    assert.strictEqual(emailValue, '', 'Email field should be empty');
    assert.strictEqual(passwordValue, '', 'Password field should be empty');
    assert.strictEqual(
      await loginButton.isEnabled(),
      false,
      'Login button should be disabled when fields are empty'
    );
  });
});

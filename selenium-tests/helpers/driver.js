const { Builder, By, until } = require('selenium-webdriver');
const chrome = require('selenium-webdriver/chrome');
const config = require('../config');

async function createDriver() {
  const options = new chrome.Options();
  options.addArguments('--window-size=1920,1080', '--incognito');

  return new Builder().forBrowser('chrome').setChromeOptions(options).build();
}

async function clearSession(driver) {
  await driver.manage().deleteAllCookies();
  await driver.get(config.baseUrl);
  await driver.executeScript('localStorage.clear(); sessionStorage.clear();');
  await driver.navigate().refresh();
}

async function waitForUrl(driver, path) {
  await driver.wait(until.urlContains(path), 10000);
}

module.exports = {
  createDriver,
  clearSession,
  waitForUrl,
  By,
  until,
};

package com;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class GoogleSearchPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    @FindBy(name = "q")
    private WebElement searchBox;

    // Alternative locators for search button
    @FindBy(css = "input[value='Google Search']")
    private WebElement googleSearchButton;

    @FindBy(css = "input[type='submit'][value*='Search']")
    private WebElement searchSubmitButton;

    @FindBy(css = "div[jsname*='VlcLAe'] input[name='btnK']")
    private WebElement searchButtonInForm;

    public GoogleSearchPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    public void navigateToGoogle() {
        driver.get("https://www.google.com");
        wait.until(ExpectedConditions.titleContains("Google"));
        wait.until(ExpectedConditions.elementToBeClickable(searchBox));
    }

    // Method 1: Press ENTER key instead of clicking button
    public void searchUsingEnter(String query) {
        searchBox.clear();
        searchBox.sendKeys(query);
        searchBox.sendKeys(Keys.ENTER);
        waitForSearchResults();
    }

    // Method 2: Wait for button to be clickable and click
    public void searchUsingButtonClick(String query) {
        searchBox.clear();
        searchBox.sendKeys(query);

        // Wait for suggestions to appear and disappear
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("ul[role='listbox']")));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.cssSelector("ul[role='listbox']")));

        // Try multiple button locators
        try {
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("input[value='Google Search']"))).click();
        } catch (Exception e) {
            try {
                wait.until(ExpectedConditions.elementToBeClickable(
                        By.cssSelector("div[jsname*='VlcLAe'] input[name='btnK']"))).click();
            } catch (Exception ex) {
                // Fallback to ENTER key
                searchBox.sendKeys(Keys.ENTER);
            }
        }

        waitForSearchResults();
    }

    // Method 3: Use JavaScript click
    public void searchUsingJavaScript(String query) {
        searchBox.clear();
        searchBox.sendKeys(query);

        WebElement searchBtn = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.cssSelector("input[value='Google Search']")));

        // JavaScript click as fallback
        ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", searchBtn);

        waitForSearchResults();
    }

    private void waitForSearchResults() {
        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.id("search")));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.cssSelector(".loading, .progress-bar")));
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public boolean isSearchResultsDisplayed() {
        return wait.until(ExpectedConditions.presenceOfElementLocated(
                By.id("search"))).isDisplayed();
    }

    public String getFirstResultTitle() {
        WebElement firstResult = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.cssSelector("#search h3")));
        return firstResult.getText();
    }


}
package com;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SeleniumUtils {
    public static void fillTextReadOnly(WebDriver driver, WebDriverWait wait, String value, String id) {
        
        WebElement birthPlaceInput = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.name(id)));

        ((JavascriptExecutor) driver).executeScript("arguments[0].value = '" + value + "';",
                birthPlaceInput);

    }

    public static void fillLoginForm(WebDriver driver, WebDriverWait wait, String userId, String password) {
        // Fill user ID
        WebElement userIdField = wait.until(ExpectedConditions.elementToBeClickable(
                By.name("userId")));
        userIdField.clear();
        userIdField.sendKeys(userId);
        System.out.println("Filled user ID: " + userId);

        // Fill password
        WebElement passwordField = driver.findElement(By.name("passwd"));
        passwordField.clear();
        passwordField.sendKeys(password);
        System.out.println("Filled password");

        // Click submit button
        WebElement submitButton = driver.findElement(By.cssSelector("input[type='submit'][value='تاييد']"));
        submitButton.click();
        System.out.println("Clicked submit button");
    }

    public static void fillTextField(WebDriver driver, WebDriverWait wait, String value, String id) {
        // Fill user ID
        WebElement userIdField = wait.until(ExpectedConditions.elementToBeClickable(
                By.name(id)));
        userIdField.clear();
        userIdField.sendKeys(value);

    }

    public static void select(WebDriver driver, WebDriverWait wait, String value, String id) {

//**************************************
        WebElement dropdown = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.name(id)));

        Select relationSelect = new Select(dropdown);

// Select by value attribute
        relationSelect.selectByValue(value);

    }
}


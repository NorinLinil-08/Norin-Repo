package com.norin.selenium;
import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.chrome.ChromeDriver;

public class amazonSearch {
    @Test
    public void testAmazonSearch() {
        // Test implementation goes here
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.amazon.com");
        driver.manage().window().maximize();
        // Add search functionality and assertions here
        WebElement searchElement = driver.findElement(By.id("nav-bb-search"));
        searchElement.sendKeys("sunscreen for oily skin");
        searchElement.submit();
        driver.quit();
    }
}

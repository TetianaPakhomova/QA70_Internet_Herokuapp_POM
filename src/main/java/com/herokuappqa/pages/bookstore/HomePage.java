package com.herokuappqa.pages.bookstore;

import com.herokuappqa.core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void openExample(String exampleName) {
        click(driver.findElement(By.linkText(exampleName)));
    }

    public boolean isExampleAvailable(String exampleName) {
        return !driver.findElements(By.linkText(exampleName)).isEmpty();
    }


}

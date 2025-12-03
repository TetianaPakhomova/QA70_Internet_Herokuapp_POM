package com.herokuappqa.pages.bookstore;

import com.herokuappqa.core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class JSAlertsPage extends BasePage {

    private By jsAlertButton = By.xpath("//button[text()='Click for JS Alert']");
    private By jsConfirmButton = By.xpath("//button[text()='Click for JS Confirm']");
    private By jsPromptButton = By.xpath("//button[text()='Click for JS Prompt']");
    private By resultText = By.id("result");

    public JSAlertsPage(WebDriver driver) {
        super(driver);
    }

    public void clickAlert() {
        click(driver.findElement(jsAlertButton));
    }

    public void clickConfirm() {
        click(driver.findElement(jsConfirmButton));
    }

    public void clickPrompt() {
        click(driver.findElement(jsPromptButton));
    }

    public String getResultText() {
        return driver.findElement(resultText).getText();
    }
}

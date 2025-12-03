package com.herokuappqa.tests;

import com.herokuappqa.core.TestBase;
import com.herokuappqa.pages.bookstore.HomePage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AlertsFrameWindowsTests extends TestBase {

    private HomePage homePage;

    @BeforeEach
    public void initPages() {
        homePage = new HomePage(driver);
    }

    @Test
    public void jsAlertTest() {
        homePage.openExample("JavaScript Alerts");
        driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();

        Alert alert = driver.switchTo().alert();
        assertEquals("I am a JS Alert", alert.getText());
        alert.accept();

        String resultText = driver.findElement(By.id("result")).getText();
        assertEquals("You successfully clicked an alert", resultText);
    }

    @Test
    public void jsConfirmTest() {
        homePage.openExample("JavaScript Alerts");
        driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();

        Alert alert = driver.switchTo().alert();
        assertEquals("I am a JS Confirm", alert.getText());
        alert.dismiss();

        String resultText = driver.findElement(By.id("result")).getText();
        assertEquals("You clicked: Cancel", resultText);
    }

    @Test
    public void jsPromptTest() {
        homePage.openExample("JavaScript Alerts");
        driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();

        Alert alert = driver.switchTo().alert();
        alert.sendKeys("Hello");
        alert.accept();

        String resultText = driver.findElement(By.id("result")).getText();
        assertEquals("You entered: Hello", resultText);
    }

    @Test
    public void iframeTest() {
        homePage.openExample("Frames");
        driver.findElement(By.linkText("iFrame")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.id("mce_0_ifr")));

        var editorBody = driver.findElement(By.id("tinymce"));

        editorBody.sendKeys(Keys.chord(Keys.CONTROL, "a")); // выделяем всё
        editorBody.sendKeys(Keys.DELETE);                   // удаляем текст

        editorBody.sendKeys("Test text in iframe");

        driver.switchTo().defaultContent();

        String heading = driver.findElement(By.tagName("h3")).getText();
        assertEquals("An iFrame containing the TinyMCE WYSIWYG Editor", heading);
    }

    @Test
    public void newWindowTest() {
        homePage.openExample("Multiple Windows");

        String originalWindow = driver.getWindowHandle();
        driver.findElement(By.linkText("Click Here")).click();

        for (String windowHandle : driver.getWindowHandles()) {
            if (!windowHandle.equals(originalWindow)) {
                driver.switchTo().window(windowHandle);
                break;
            }
        }

        String newWindowText = driver.findElement(By.tagName("h3")).getText();
        assertEquals("New Window", newWindowText);

        driver.close(); // закрываем новое окно
        driver.switchTo().window(originalWindow); // возвращаемся в исходное
    }
}
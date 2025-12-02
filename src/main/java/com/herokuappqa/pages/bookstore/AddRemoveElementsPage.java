package com.herokuappqa.pages.bookstore;

import com.herokuappqa.core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class AddRemoveElementsPage extends BasePage {

    private By addButton = By.xpath("//button[text()='Add Element']");
    private By deleteButtons = By.cssSelector("button.added-manually");

    public AddRemoveElementsPage(WebDriver driver) {
        super(driver);
    }


    public void clickAddButton() {
        click(driver.findElement(addButton));
    }

    public void deleteFirstElement() {
        List<WebElement> buttons = driver.findElements(deleteButtons);
        if (!buttons.isEmpty()) {
            click(buttons.get(0));
        }
    }

    public int getDeleteButtonsCount() {
        List<WebElement> buttons = driver.findElements(deleteButtons);
        return buttons.size(); // вернёт 0, если кнопок нет
    }
}
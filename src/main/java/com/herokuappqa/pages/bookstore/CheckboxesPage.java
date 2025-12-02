package com.herokuappqa.pages.bookstore;

import com.herokuappqa.core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CheckboxesPage extends BasePage {

    private By checkboxes = By.cssSelector("#checkboxes input");

    public CheckboxesPage(WebDriver driver) {
        super(driver);
    }

    public void checkBox(int index) {
        WebElement box = driver.findElements(checkboxes).get(index);
        if (!box.isSelected()) {
            click(box);
        }
    }

    public void uncheckBox(int index) {
        WebElement box = driver.findElements(checkboxes).get(index);
        if (box.isSelected()) {
            click(box);
        }
    }

    public boolean isChecked(int index) {
        return driver.findElements(checkboxes).get(index).isSelected();
    }
}

package com.herokuappqa.pages.bookstore;

import com.herokuappqa.core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class FileUploadPage extends BasePage {

    public FileUploadPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(id = "file-upload")
    private WebElement fileInput;

    @FindBy(id = "file-submit")
    private WebElement uploadButton;

    @FindBy(id = "uploaded-files")
    private WebElement uploadedFilesText;

    @FindBy(tagName = "h3")
    private WebElement pageTitle;

    public FileUploadPage stepInputFile(String path) {
        scrollWithJS(0, 100);
        type(fileInput, path);
        return this;
    }

    public FileUploadPage stepClickUpload() {
        scrollWithJS(0, 50);
        click(uploadButton);
        return this;
    }

    public String stepGetUploadedFileName() {
        scrollWithJS(0, 50);
        return uploadedFilesText.getText();
    }

    public boolean isFileInputDisplayed() {
        return fileInput.isDisplayed();
    }

    public boolean isUploadButtonDisplayed() {
        return uploadButton.isDisplayed();
    }

    public boolean isPageTitleCorrect() {
        return pageTitle.getText().contains("File Upload");
    }

    public List<WebElement> getAllButtons() {
        return driver.findElements(By.xpath("//button | //input[@type='submit']"));
    }
}
package com.herokuappqa.tests;

import com.herokuappqa.core.TestBase;
import com.herokuappqa.pages.bookstore.FileUploadPage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class FileUploadPageTests extends TestBase {

    private FileUploadPage uploadPage;

    @BeforeEach
    public void openPage() {
        driver.get("https://the-internet.herokuapp.com/upload");
        uploadPage = new FileUploadPage(driver);
    }

    @Test
    public void testFileUploadPageElements() {
        assertTrue(uploadPage.isFileInputDisplayed());
        assertTrue(uploadPage.isUploadButtonDisplayed());
        assertTrue(uploadPage.isPageTitleCorrect());
    }
}
package com.herokuappqa.tests;

import com.herokuappqa.pages.bookstore.NestedFramesPage;
import com.herokuappqa.core.TestBase;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class NestedFramesTests extends TestBase {

    private NestedFramesPage framesPage;

    @BeforeEach
    public void initPages() {
        framesPage = new NestedFramesPage(driver);
    }

    @Test
    public void nestedFramesTest() {
        driver.get("https://the-internet.herokuapp.com/nested_frames");

        framesPage.switchToTopLeft();
        assertEquals("LEFT", framesPage.getBodyText());

        framesPage.switchToTopMiddle();
        assertEquals("MIDDLE", framesPage.getBodyText());

        framesPage.switchToTopRight();
        assertEquals("RIGHT", framesPage.getBodyText());

        framesPage.switchToBottom();
        assertEquals("BOTTOM", framesPage.getBodyText());
    }
}
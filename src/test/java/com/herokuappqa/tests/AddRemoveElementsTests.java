package com.herokuappqa.tests;

import com.herokuappqa.core.TestBase;
import com.herokuappqa.pages.bookstore.AddRemoveElementsPage;
import com.herokuappqa.pages.bookstore.HomePage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AddRemoveElementsTests extends TestBase {

    private HomePage homePage;
    private AddRemoveElementsPage elementsPage;

    @BeforeEach
    public void initPages() {
        homePage = new HomePage(driver);
        homePage.openExample("Add/Remove Elements");
        elementsPage = new AddRemoveElementsPage(driver);
    }

    @Test
    public void addElementTest() {
        elementsPage.clickAddButton();
        assertEquals(1, elementsPage.getDeleteButtonsCount());
    }

    @Test
    public void deleteElementTest() {
        elementsPage.clickAddButton();
        assertEquals(1, elementsPage.getDeleteButtonsCount());
        elementsPage.deleteFirstElement();
        assertEquals(0, elementsPage.getDeleteButtonsCount());
    }
}
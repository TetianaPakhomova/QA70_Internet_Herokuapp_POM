package com.herokuappqa.tests;

import com.herokuappqa.core.TestBase;
import com.herokuappqa.pages.bookstore.CheckboxesPage;
import com.herokuappqa.pages.bookstore.HomePage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class CheckboxesTests extends TestBase {

    private HomePage homePage;
    private CheckboxesPage checkboxesPage;

    @BeforeEach
    public void initPages() {
        homePage = new HomePage(driver);
        homePage.openExample("Checkboxes");
        checkboxesPage = new CheckboxesPage(driver);
    }

    @Test
    public void checkCheckboxTest() {
        checkboxesPage.checkBox(0);
        assertTrue(checkboxesPage.isChecked(0));
    }

    @Test
    public void uncheckCheckboxTest() {
        checkboxesPage.uncheckBox(1);
        assertFalse(checkboxesPage.isChecked(1));
    }
}

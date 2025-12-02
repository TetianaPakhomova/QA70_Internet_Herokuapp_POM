package com.herokuappqa.tests;

import com.herokuappqa.core.TestBase;
import com.herokuappqa.pages.bookstore.HomePage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class HomePageTests extends TestBase {

    private HomePage homePage;

    @BeforeEach
    public void initPages() {
        homePage = new HomePage(driver);
    }

    @Test
    public void openAddRemoveElementsExampleTest() {
        assertTrue(homePage.isExampleAvailable("Add/Remove Elements"));
        homePage.openExample("Add/Remove Elements");

    }
}

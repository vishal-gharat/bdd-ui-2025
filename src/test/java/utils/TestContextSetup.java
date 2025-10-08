package utils;

import pageObjects.PageObjectsManager;
import java.io.IOException;

public class TestContextSetup {
    public String productNameHomePage;
    public PageObjectsManager pageObjectsManager;
    public TestBase testBase;
    public GenericUtils genericUtils;

    public TestContextSetup() throws IOException {
        testBase = new TestBase();
        pageObjectsManager = new PageObjectsManager(testBase.WebDriverManager());
        genericUtils = new GenericUtils(testBase.WebDriverManager());
    }
}

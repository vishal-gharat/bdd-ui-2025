package pageObjects;

import org.openqa.selenium.WebDriver;

public class PageObjectsManager {
    public WebDriver driver;
    public LandingPageObjects landingPage;
    public OffersPageObjects offersPage;
    public CheckoutPageObjects checkoutPage;
    public AutomationPracticePageObjects automationPracticePage;

    public PageObjectsManager(WebDriver driver) {
        this.driver = driver;
    }

    public LandingPageObjects getLandingPageObject() {
        landingPage = new LandingPageObjects(driver);
        return landingPage;
    }

    public OffersPageObjects getOffersPageObject() {
        offersPage = new OffersPageObjects(driver);
        return offersPage;
    }

    public CheckoutPageObjects getCheckoutPageObject() {
        checkoutPage = new CheckoutPageObjects(driver);
        return checkoutPage;
    }

    public AutomationPracticePageObjects getAutomationPracticePageObject() {
        automationPracticePage = new AutomationPracticePageObjects(driver);
        return automationPracticePage;
    }
}
package stepDefinitions;

import io.cucumber.java.en.Then;
import org.testng.Assert;
import pageObjects.OffersPageObjects;
import utils.TestContextSetup;

public class OffersPageStepDefinition {
    public String offersPageUrl = "https://rahulshettyacademy.com/seleniumPractise/#/offers";
    public String productNameOffersPage;
    TestContextSetup testContextSetup;
    OffersPageObjects offersPageObjects;

    public OffersPageStepDefinition(TestContextSetup testContextSetup){
        this.testContextSetup=testContextSetup;
        this.offersPageObjects = testContextSetup.pageObjectsManager.getOffersPageObject();
    }

    @Then("^user searched the same shortname (.+) in offers page to check if product exist$")
    public void user_searched_the_same_shortname_in_offers_page_to_check_if_product_exist(String shortName) throws InterruptedException {
        testContextSetup.genericUtils.navigateToUrl(offersPageUrl);
        Thread.sleep(2000);
        offersPageObjects.searchProduct(shortName);
        productNameOffersPage = offersPageObjects.getProductName();
        System.out.println("Product name after extracting from Offers page is :" + productNameOffersPage);
        Assert.assertEquals(productNameOffersPage, testContextSetup.productNameHomePage);
        System.out.println("Product name is matched on home page and offers page as Tomato");
    }
}

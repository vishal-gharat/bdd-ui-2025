package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pageObjects.LandingPageObjects;
import utils.TestContextSetup;

public class LandingPageStepDefinition {
    TestContextSetup testContextSetup;
    LandingPageObjects landingPageObjects;
    public String homePageUrl = "https://rahulshettyacademy.com/seleniumPractise/#/";

    public LandingPageStepDefinition(TestContextSetup testContextSetup){
        this.testContextSetup=testContextSetup;
        this.landingPageObjects = testContextSetup.pageObjectsManager.getLandingPageObject();
    }

    @Given("user is on GreenKart landing page")
    public void user_is_on_green_kart_landing_page() {
        String currentUrl = testContextSetup.genericUtils.getCurrentUrl();
        Assert.assertEquals(currentUrl, homePageUrl);
        System.out.println("User is on GreenKart landing page");
    }

    @When("^user searched with shortname (.+) and extracted actual name of product$")
    public void user_searched_with_shortname_and_extracted_actual_name_of_product(String shortName) throws InterruptedException {
        landingPageObjects.searchProduct(shortName);
        Thread.sleep(2000);
        testContextSetup.productNameHomePage = landingPageObjects.getProductName();
        System.out.println("Product name after extracting from Home page is :" + testContextSetup.productNameHomePage);
    }

    @When("added {string} items of the selected product to cart")
    public void added_items_of_the_selected_product_to_cart(String string) {
        landingPageObjects.addItemsToCart(string);
        landingPageObjects.clickAddToCart();
        System.out.println("Items are added to cart");
    }
}

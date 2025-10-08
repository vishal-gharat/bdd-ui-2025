package stepDefinitions;

import io.cucumber.java.en.Then;
import org.testng.Assert;
import pageObjects.CheckoutPageObjects;
import utils.TestContextSetup;

public class CheckoutPageStepDefinition {
    TestContextSetup testContextSetup;
    CheckoutPageObjects checkoutPageObjects;
    public static final String expectedCodeAppliedText = "Code applied ..!";

    public CheckoutPageStepDefinition(TestContextSetup testContextSetup){
        this.testContextSetup = testContextSetup;
        this.checkoutPageObjects = testContextSetup.pageObjectsManager.getCheckoutPageObject();
    }

    @Then("^user proceeds to checkout and validate the (.+) items in checkout page$")
    public void user_proceeds_to_checkout_and_validate_the_tom_items_in_checkout_page(String itemName) {
        checkoutPageObjects.clickCartIcon();
        checkoutPageObjects.clickProceedBtn();
        Assert.assertTrue(checkoutPageObjects.verifyApplyBtn());
        Assert.assertTrue(checkoutPageObjects.verifyPlaceOrderBtn());
    }
    @Then("^verify user has ability to enter promo code (.+) and place the order$")
    public void verify_user_has_ability_to_enter_promo_code_rahulshettyacademy_and_place_the_order(String promoCode) {
        checkoutPageObjects.enterPromoCode(promoCode);
        checkoutPageObjects.clickApplyBtn();
        String actualCodeAppliedtxt = checkoutPageObjects.verifyCodeAppliedtxt();
        Assert.assertEquals(actualCodeAppliedtxt, expectedCodeAppliedText);
        System.out.println("Promo code applied successfully...");
        checkoutPageObjects.clickPlaceOrderBtn();
        System.out.println("Order is placed successfully...");
    }

    @Then("verify if the order is placed successfully")
    public void verify_if_the_order_is_placed_successfully(){

    }

}

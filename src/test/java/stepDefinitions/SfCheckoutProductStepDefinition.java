package stepDefinitions;

import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class SfCheckoutProductStepDefinition {
    public WebDriver driver;
    public String extractedNameHomePage;

    @Given("user is on GreenKart landing page new")
    public void user_is_on_green_kart_landing_page_new() {
        System.setProperty("webdriver.chrome.driver", "src/test/resources/chromedriver.exe");
        driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
    }
    @When("^user searched with shortname (.+) and extracted actual name of product new$")
    public void user_searched_with_shortname_tom_and_extracted_actual_name_of_product_new(String shortName) throws InterruptedException {
        driver.findElement(By.cssSelector("input.search-keyword")).sendKeys(shortName);
        Thread.sleep(2000);
        extractedNameHomePage = driver.findElement(By.cssSelector("h4.product-name")).getText().split("-")[0].trim();
        System.out.println(extractedNameHomePage);
    }
    @When("^added (.+) items of the selected product to cart new$")
    public void added_items_of_the_selected_product_to_cart_new(int items) {
        for(int i=0; i<items-1; i++){
            driver.findElement(By.cssSelector("a.increment")).click();
        }
    }
    @Then("user proceeds to checkout and validate the Tom items in checkout page new")
    public void user_proceeds_to_checkout_and_validate_the_tom_items_in_checkout_page_new() throws InterruptedException {
        driver.findElement(By.xpath("//div[@class='product-action']/button")).click();
        driver.findElement(By.xpath("//a[@class='cart-icon']/img")).click();
        driver.findElement(By.xpath("//div[@class='action-block']/button[contains(text(),'PROCEED TO CHECKOUT')]")).click();
        Thread.sleep(2000);
        String extractedNameCheckOutPage = driver.findElement(By.cssSelector("p.product-name")).getText().split("-")[0].trim();
        Assert.assertEquals(extractedNameCheckOutPage, extractedNameHomePage);
    }
    @Then("verify user has ability to enter promo code rahulshettyacademy and place the order new")
    public void verify_user_has_ability_to_enter_promo_code_rahulshettyacademy_and_place_the_order_new() {

    }
    @Then("verify if the order is placed successfully new")
    public void verify_if_the_order_is_placed_successfully_new() {

    }
}

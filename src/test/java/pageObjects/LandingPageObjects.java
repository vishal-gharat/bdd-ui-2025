package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LandingPageObjects {
    public WebDriver driver;

    public LandingPageObjects(WebDriver driver){
        this.driver=driver;
    }

    By search = By.xpath("//input[@type='search']");
    By productName = By.xpath("//div[@class='products-wrapper']//h4");
    By incrementBtn = By.xpath("//div[@class='stepper-input']/a[@class='increment']");
    By addToCartBtn = By.xpath("//button[contains(text(), 'ADD TO CART')]");

    public void searchProduct(String name){
        driver.findElement(search).sendKeys(name);
    }

    public String getProductName(){
        return driver.findElement(productName).getText().split("-")[0].trim();
    }

    public void addItemsToCart(String itemsCount){
        int items = Integer.parseInt(itemsCount);
        for(int i=1; i<=items-1; i++){
            driver.findElement(incrementBtn).click();
        }
    }

    public void clickAddToCart(){
        driver.findElement(addToCartBtn).click();
    }
}

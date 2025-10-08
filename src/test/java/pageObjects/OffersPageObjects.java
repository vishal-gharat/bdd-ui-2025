package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OffersPageObjects {
    public WebDriver driver;

    public OffersPageObjects(WebDriver driver){
        this.driver=driver;
    }

    By search = By.id("search-field");
    By productName = By.xpath("//table[@class='table table-bordered']//td[1]");

    public void searchProduct(String shortName){
        driver.findElement(search).sendKeys(shortName);
    }

    public String getProductName(){
        return driver.findElement(productName).getText();
    }
}

package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutPageObjects {
    public WebDriver driver;

    public CheckoutPageObjects(WebDriver driver){
        this.driver = driver;
    }

    By cartIcon = By.xpath("//a[@class='cart-icon']/img");
    By proceedBtn = By.xpath("//div[@class='action-block']/button[contains(text(), 'PROCEED TO CHECKOUT')]");
    By applyBtn = By.xpath("//div[@class='promoWrapper']/button[@class='promoBtn']");
    By placeOrderBtn = By.xpath("//button[contains(text(), 'Place Order')]");
    By promoCodetxt = By.cssSelector("input.promoCode");
    By codeAppliedtxt = By.cssSelector("span.promoInfo");

    public void clickCartIcon(){
        driver.findElement(cartIcon).click();
    }

    public void clickProceedBtn(){
        driver.findElement(proceedBtn).click();
    }

    public boolean verifyApplyBtn(){
        return driver.findElement(applyBtn).isDisplayed();
    }

    public boolean verifyPlaceOrderBtn(){
        return driver.findElement(placeOrderBtn).isDisplayed();
    }

    public void enterPromoCode(String promoCode){
        driver.findElement(promoCodetxt).sendKeys(promoCode);
    }

    public void clickApplyBtn(){
        driver.findElement(applyBtn).click();
    }

    public String verifyCodeAppliedtxt(){
        WebDriverWait webDriverWait = new WebDriverWait(driver, Duration.ofSeconds(10));
        webDriverWait.until(ExpectedConditions.visibilityOfElementLocated(codeAppliedtxt));
        return driver.findElement(codeAppliedtxt).getText();
    }

    public void clickPlaceOrderBtn(){
        driver.findElement(placeOrderBtn).click();
    }
}

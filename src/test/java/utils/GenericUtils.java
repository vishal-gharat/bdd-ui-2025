package utils;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.List;
import java.util.Objects;

public class GenericUtils {
    public WebDriver driver;
    public WebDriverWait webDriverWait;
    public long pageLoadTimeout = 10;

    public GenericUtils(WebDriver driver){
        this.driver = driver;
    }

    public void navigateToUrl(String url){
        driver.navigate().to(url);
    }

    public String getCurrentUrl(){
        return driver.getCurrentUrl();
    }

    public void assertSuggestions(List<String> actualOptions, List<String> options){
        for(int i=0; i<options.size(); i++){
            Assert.assertEquals(actualOptions.get(i), options.get(i));
        }
    }

    public void waitForElementToBeVisible(By locator, int timeInSeconds){
        waitForPageLoad();
        if(webDriverWait == null){
            webDriverWait = new WebDriverWait(driver, Duration.ofSeconds(timeInSeconds));
            webDriverWait.until(ExpectedConditions.visibilityOfElementLocated((locator)));
        }
        webDriverWait.until(ExpectedConditions.visibilityOfElementLocated((locator)));
    }

    public void waitForPageLoad() {
        waitForPageLoad(pageLoadTimeout);
        waitForAjaxRequests(pageLoadTimeout);
        waitForDynamicDOMUpdates(pageLoadTimeout);
    }

    private void waitForPageLoad(long timeout) {
        new WebDriverWait(driver, Duration.ofSeconds(timeout)).until(
                wd -> Objects.equals(((JavascriptExecutor) wd)
                        .executeScript("return document.readyState"), "complete")
        );
    }

    private void waitForAjaxRequests(long timeout) {
        new WebDriverWait(driver, Duration.ofSeconds(timeout)).until(
                wd -> (Boolean) ((JavascriptExecutor) wd)
                        .executeScript("return window.jQuery ? jQuery.active === 0 : true;")
        );
    }

    private void waitForDynamicDOMUpdates(long timeout) {
        new WebDriverWait(driver, Duration.ofSeconds(timeout)).until(
                wd -> (Boolean) ((JavascriptExecutor) wd)
                        .executeScript("return document.body.innerText.trim().length > 0;")
        );
    }

    public void scrollToElement(By locator){
        WebElement element = driver.findElement(locator);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true)", element);
    }
}

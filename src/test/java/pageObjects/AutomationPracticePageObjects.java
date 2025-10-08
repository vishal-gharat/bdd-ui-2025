package pageObjects;

import io.cucumber.java.en.Then;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.GenericUtils;
import utils.TestBase;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class AutomationPracticePageObjects {
    public WebDriver driver;
    public GenericUtils genericUtils;
    public String automationPracticeUrl = "https://rahulshettyacademy.com/AutomationPractice/";
    public String parentWindow;
    public String parentTab;
    public Alert alert;

    public AutomationPracticePageObjects(WebDriver driver){
        this.driver = driver;
        this.genericUtils = new GenericUtils(this.driver);
    }

    By radioBtn1 = By.xpath("//div[@id='radio-btn-example']//input[@value='radio1']");
    By radioBtn2 = By.xpath("//div[@id='radio-btn-example']//input[@value='radio2']");
    By radioBtn3 = By.xpath("//div[@id='radio-btn-example']//input[@value='radio3']");
    By suggestionTxtBox = By.id("autocomplete");
    By suggestionTxt;
    By dropDownId = By.id("dropdown-class-example");
    By checkBox = By.xpath("//div[@id='checkbox-example']//input[@value='option2']");;
    By checkBoxLabel = By.xpath("//div[@id='checkbox-example']//label[2]");
    By openWindowBtn = By.id("openwindow");
    By emailIdTxt = By.xpath("//div[@class='cont']/span");
    By openTabBtn = By.id("opentab");
    By nameTxtbox = By.id("name");
    By alertBtn = By.id("alertbtn");
    By confirmBtb = By.id("confirmbtn");
    By webTableExample = By.xpath("//table[@id='product' and @name='courses']");


    public void clickRadio1(){
        driver.findElement(radioBtn1).click();
    }

    public boolean radioButtonEnabled(){
        return driver.findElement(radioBtn2).isEnabled();
    }

    public boolean radioButtonDisabled(){
        return !driver.findElement(radioBtn3).isEnabled();
    }

    public void openHomePage(){
        genericUtils.navigateToUrl(automationPracticeUrl);
    }

    public void enterSuggestion(String suggestion){
        driver.findElement(suggestionTxtBox).sendKeys(suggestion);
    }

    public List<String> verifyOptionsAreDisplayed(List<String> options){
        List<String> actualOptions = new ArrayList<>();
        for(int i=0; i<options.size(); i++){
            suggestionTxt = By.xpath("//div[@class='ui-menu-item-wrapper' and text()='"+options.get(i)+"']");
            genericUtils.waitForElementToBeVisible(suggestionTxt, 10);
            actualOptions.add(i, driver.findElement(suggestionTxt).getText());
            System.out.println(actualOptions.get(i));
        }
        return  actualOptions;
    }

    public String selectDropDownValue(String option) {
        genericUtils.waitForElementToBeVisible(dropDownId, 10);
        WebElement weDropDownId = driver.findElement(dropDownId);
        Select ddValue = new Select(weDropDownId);
        ddValue.selectByValue(option);
        return ddValue.getFirstSelectedOption().getText();
    }

    public String selectCheckboxValue(String option) {
        genericUtils.waitForElementToBeVisible(checkBox, 10);
        driver.findElement(checkBox).click();
        genericUtils.waitForElementToBeVisible(checkBoxLabel, 10);
        return driver.findElement(checkBoxLabel).getText();
    }

    public void clickOpenWindow(){
        parentWindow = driver.getWindowHandle();
        genericUtils.waitForElementToBeVisible(openWindowBtn, 10);
        driver.findElement(openWindowBtn).click();
    }

    public void switchToNewWindow(){
        Set<String> allWindows = driver.getWindowHandles();
        for(String window : allWindows){
            if(!window.equals(parentWindow)){
                driver.switchTo().window(window);
                genericUtils.waitForPageLoad();
                break;
            }
        }
    }

    public String getEmailIdInNewWindow(){
        return driver.findElement(emailIdTxt).getText();
    }

    public void closeNewWindow(){
        if(!driver.getWindowHandle().equals(parentWindow)){
            driver.close();
        }
    }

    public void clickOpenTab(){
        parentTab = driver.getWindowHandle();
        genericUtils.waitForElementToBeVisible(openTabBtn, 10);
        driver.findElement(openTabBtn).click();
    }

    public void switchToNewTab(){
        Set<String> allTabs = driver.getWindowHandles();
        for(String tab : allTabs){
            if(!tab.equals(parentTab)){
                driver.switchTo().window(tab);
                genericUtils.waitForPageLoad();
                break;
            }
        }
    }

    public void closeNewTab(){
        if(!driver.getWindowHandle().equals(parentTab)){
            driver.close();
        }
    }

    public void enterUserName(String username){
        genericUtils.waitForPageLoad();
        genericUtils.waitForElementToBeVisible(nameTxtbox, 10);
        driver.findElement(nameTxtbox).sendKeys(username);
    }

    public String getAlertPopupMessage(String username){
        alert = driver.switchTo().alert();
        return "Hello "+username+", share this practice page and share your knowledge";
    }

    public void clickAlert(){
        driver.findElement(alertBtn).click();
    }

    public void closeAlertPopup(){
        alert.accept();
    }

    public void clickConfirm(){
        driver.findElement(confirmBtb).click();
    }

    public String getConfirmPopupMessage(String username){
        alert = driver.switchTo().alert();
        return "Hello "+username+", Are you sure you want to confirm?";
    }

    public void cancelConfirmPopup(){
        alert.dismiss();
    }

    public void scrollToWebTableExample(){
        genericUtils.scrollToElement(webTableExample);
    }

    By prices = By.xpath("//table[@id='product' and @name='courses']//tr/td[3]");
    By courses = By.xpath("//table[@id='product' and @name='courses']//tr/td[2]");
    By instructors = By.xpath("//table[@id='product' and @name='courses']//tr/td[1]");

    public void getCoursesForPrice(String price){
        List<WebElement> allPrices = driver.findElements(prices);
        List<WebElement> allCourses = driver.findElements(courses);

        for(int i=0; i<allPrices.size(); i++){
            String actualPrice = allPrices.get(i).getText();
            if(actualPrice.equalsIgnoreCase(price)){
                String course = allCourses.get(i).getText();
                System.out.println("Courses for price "+actualPrice+" are :" + course);
                System.out.println("*****************************************************");
            }
        }
    }

    public void getInstructorForCourse(String price){
        List<WebElement> allPrices = driver.findElements(prices);
        List<WebElement> allInstuctors = driver.findElements(instructors);

        for(int i=0; i<allPrices.size(); i++){
            String actualPrice = allPrices.get(i).getText();
            if(actualPrice.equalsIgnoreCase(price)){
                String instructor = allInstuctors.get(i).getText();
                System.out.println("Instructor for price "+actualPrice+" is :" + instructor);
                if(instructor.equalsIgnoreCase(allInstuctors.get(i+1).getText())){
                    break;
                }
            }
        }
    }
}

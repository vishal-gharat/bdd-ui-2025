package stepDefinitions;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import utils.TestContextSetup;
import java.io.File;
import java.io.IOException;

public class Hooks {
    TestContextSetup testContextSetup;
    WebDriver driver;

    public Hooks(TestContextSetup testContextSetup) throws IOException {
        this.testContextSetup = testContextSetup;
        driver = testContextSetup.testBase.WebDriverManager();
    }

    @After
    public void closeBrowser() throws IOException {
        testContextSetup.testBase.WebDriverManager().quit();
    }

    @AfterStep
    public void takeScreenshot(Scenario scenario) throws IOException {
        driver = testContextSetup.testBase.WebDriverManager();
        if(scenario.isFailed()){
            File sourcePath = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            byte[] fileContent =  FileUtils.readFileToByteArray(sourcePath);
            scenario.attach(fileContent, "image/png", "image");
        }
    }
}

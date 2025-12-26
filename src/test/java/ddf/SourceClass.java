package ddf;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.util.HashMap;
import java.util.Map;

public class SourceClass {

    WebDriver driver;
    @BeforeMethod
    public void demoSetup()
    {
        driver = new ChromeDriver();
        ChromeOptions options = new ChromeOptions();
        // Preferences map
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);  // Disables password save popup
        prefs.put("profile.password_manager_enabled", false);  // Disables password manager

        options.setExperimentalOption("prefs", prefs);

        // Optional: run in incognito mode to prevent stored password prompts
        options.addArguments("--incognito");

        // Optional: start maximized
        options.addArguments("start-maximized");

        // Launch browser
        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
    }

    @AfterMethod
    public void closeApp()
    {
        //driver.close();
    }
}

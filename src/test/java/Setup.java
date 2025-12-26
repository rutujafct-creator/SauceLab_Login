import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Setup
{
    WebDriver d;
    @BeforeMethod
    public void demoSetup()
    {
        d = new ChromeDriver();
    }

    @AfterMethod
    public void closeApp()
    {
        //driver.close();
    }

}

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;

public class SectionScreenshot
{
    WebDriver driver;

    @BeforeMethod
    public void set()
    {
        driver= new ChromeDriver();
    }

    @Test
    public void section() throws IOException {
        driver.get("https://www.amazon.in/");
        TakesScreenshot t =(TakesScreenshot)driver;

       // WebElement w = driver.findElement(By.xpath("//h2[text()=\"Appliances for your home | Up to 55% off\"]"));

        //WebElement w = driver.findElement(By.xpath("(//div[@class=\"_Zmx1a_fluidQuadImageLabelBody_3tld0\"])[3]"));

        WebElement w = driver.findElement(By.xpath("//a[@id=\"nav-logo-sprites\"]"));
        File f1 = w.getScreenshotAs(OutputType.FILE);

        File f2 = new File("C:\\DemoScrShoot\\testSection1.png");

        FileHandler.copy(f1, f2);
    }

    @AfterMethod
    public void closeApp()
    {
        //driver.close();
    }

}

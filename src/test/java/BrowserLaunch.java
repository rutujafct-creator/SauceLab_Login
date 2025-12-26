import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class BrowserLaunch
{
   WebDriver driver;

    @BeforeMethod
    public void setUp()
   {
       driver = new ChromeDriver();
   }

   @Test
    public void launchWebsite() throws InterruptedException {
       driver.get("https://www.saucedemo.com/");
      //driver.manage().window().maximize();
      // driver.manage().window().minimize();
      Thread.sleep(2000);
       driver.findElement(By.xpath("//input[@id=\"user-name\"]")).sendKeys("standard_user");
       driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret_sauce1");
       driver.findElement(By.xpath("//*[@type=\"submit\"]")).click();
   }

   @AfterMethod
    public void browserClose()
   {
       //driver.close();
   }

}

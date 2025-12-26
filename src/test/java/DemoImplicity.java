import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class DemoImplicity
{
    WebDriver driver;
    @BeforeMethod
    public void setApp()
    {
        driver= new ChromeDriver();
    }
    @Test
    public void orangeLogin() throws InterruptedException {
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        // driver.manage().window().minimize();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        driver.findElement(By.xpath("//input[@name=\"username\"]")).sendKeys("Admin");
        driver.findElement(By.xpath("//input[@name=\"password\"]")).sendKeys("admin123");
        driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();

        driver.findElement(By.xpath("//span[@class=\"oxd-userdropdown-tab\"]")).click();
        driver.findElement(By.xpath("//a[text()=\"Logout\"]")).click();
    }

    @AfterMethod
    public void closeApp()
    {
        //driver.close();
    }
}

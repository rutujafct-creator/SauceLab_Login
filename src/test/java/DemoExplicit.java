import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class DemoExplicit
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

        WebDriverWait wt = new WebDriverWait(driver, Duration.ofSeconds(4));
        wt.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name=\"username\"]")));

        driver.findElement(By.xpath("//input[@name=\"username\"]")).sendKeys("Admin");

        wt.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name=\"password\"]")));
        driver.findElement(By.xpath("//input[@name=\"password\"]")).sendKeys("admin123");
        driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();

        wt.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@class=\"oxd-userdropdown-tab\"]")));
        driver.findElement(By.xpath("//span[@class=\"oxd-userdropdown-tab\"]")).click();

        wt.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[text()=\"Logout\"]")));
        driver.findElement(By.xpath("//a[text()=\"Logout\"]")).click();
    }

    @AfterMethod
    public void closeApp()
    {
        //driver.close();
    }
}

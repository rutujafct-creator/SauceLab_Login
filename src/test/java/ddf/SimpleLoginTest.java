package ddf;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class SimpleLoginTest
{
    WebDriver driver;
    @BeforeClass
    public void setUp()
    {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
    }

    @DataProvider(name= "loginData")
    public Object[][] getData()
    {
        return new Object[][]
                {
                        {"student", "Password123"},   // valid data
                        {"student", "wrongPass"}, // invalid
                        {"wrongUser", "wrongPass"} // invalid
                };
    }

    @Test(dataProvider = "loginData")
    public void loginTest(String username, String password)
    {
        System.out.println("Testing with username : "+username);
        System.out.println("Testing with password: "+password);

        driver.get("https://practicetestautomation.com/practice-test-login/");

        driver.findElement(By.xpath("//*[@id=\"username\"]")).clear();
        driver.findElement(By.xpath("//*[@id=\"username\"]")).sendKeys("student");

        driver.findElement(By.xpath("//*[@id=\"password\"]")).clear();
        driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("Password123");

        driver.findElement(By.xpath("//*[@id=\"submit\"]")).click();

        if(username.equals("student") && password.equals("Password123"))
        {
            String successTest = driver.findElement(By.xpath("//h1[text()=\"Logged In Successfully\"]")).getText();
            Assert.assertEquals(successTest, "Logged In Successfully");
            System.out.println("Login success : "+username +"  " +password);
        }
        else
        {
            String errorTest = driver.findElement(By.xpath("//*[@id=\"error\"]")).getText();
            Assert.assertEquals(errorTest, "Your username is invalid!");
            System.out.println("Login Failed : "+username +"  " +password);
            
        }

    }
    @AfterClass
    public void closerBrowser()
    {
        driver.quit();
    }

}

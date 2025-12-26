import org.openqa.selenium.By;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class NavigationCommand extends Setup
{
    @Test
    public void simpleNavigation() throws MalformedURLException, InterruptedException {
        //d.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        // d.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        URL orangeHRM = new URL("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        d.navigate().to(orangeHRM);

        d.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        d.findElement(By.xpath("//input[@name=\"username\"]")).sendKeys("Admin");
        d.findElement(By.xpath("//input[@name=\"password\"]")).sendKeys("admin123");
        d.findElement(By.xpath("//button[@type=\"submit\"]")).click();

        Thread.sleep(4000);
        d.navigate().back();
        // method = getCurrentUrl()
        System.out.println("login page url : "+d.getCurrentUrl());

        Thread.sleep(3000);
        d.navigate().forward();
        System.out.println("dashboard page url : "+d.getCurrentUrl());

        d.get("https://www.saucedemo.com/");
        d.findElement(By.xpath("//input[@id=\"user-name\"]")).sendKeys("standard_user");
        d.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret_sauce");
        Thread.sleep(3000);
        d.navigate().refresh();

    }
}

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AssertionPractice extends Setup
{
     @Test
    public void loginValidation()
     {
         d.get("https://www.saucedemo.com/");
         d.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("standard_user");
         d.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret_sauce");
         d.findElement(By.xpath("//*[@id=\"login-button\"]")).click();

       /*  String header = d.findElement(By.xpath("//div[text() = \"Swag Labs\"]")).getText();
         System.out.println(header);
         Assert.assertEquals(header,"Swag Lab");
         System.out.println("Navigate successfully");
         */

         String a = d.findElement(By.xpath("//span[text()=\"Products\"]")).getText();
         System.out.println(a);

         Assert.assertEquals(a, "Productss");
         System.out.println("Navigate successfully");


     }
}

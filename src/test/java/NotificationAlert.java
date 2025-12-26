import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class NotificationAlert extends Setup
{
  /*  @Test
    public void simpleAlert() throws InterruptedException {
        d.get("https://the-internet.herokuapp.com/javascript_alerts");
        d.findElement(By.xpath("//button[text()=\"Click for JS Alert\"]")).click();
        Thread.sleep(3000);
        d.switchTo().alert().accept();
      // Alert at = d.switchTo().alert();
       // System.out.println(at.getText());
    } */
  /*  @Test
    public void confirmationAlert()
    {
        d.get("https://the-internet.herokuapp.com/javascript_alerts");
        d.findElement(By.xpath("//*[@id=\"content\"]/div/ul/li[2]/button")).click();
       // d.switchTo().alert().dismiss();
        d.switchTo().alert().accept();

        String okButton = d.findElement(By.xpath("//p[@id=\"result\"]")).getText();
        System.out.println(okButton);
        Assert.assertEquals(okButton, "You clicked: Ok");
        System.out.println("ok successfully");

    }*/

    @Test
    public void promptAlert() throws InterruptedException {
        d.get("https://the-internet.herokuapp.com/javascript_alerts");
        d.findElement(By.xpath("//button[text()=\"Click for JS Prompt\"]")).click();
        Thread.sleep(3000);
        d.switchTo().alert().sendKeys("Welcome");
        Thread.sleep(2000);
        d.switchTo().alert().accept();

      //  d.switchTo().alert().dismiss();



    }
}

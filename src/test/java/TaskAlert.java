import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class TaskAlert extends Setup
{
    /*@Test
    public void denoTask()
    {
        d.get("https://demo.automationtesting.in/Alerts.html");
        d.findElement(By.xpath("//a[text()=\"Alert with OK \"]")).click();
        d.findElement(By.xpath("//button[@class=\"btn btn-danger\"]")).click();
        d.switchTo().alert().accept();
    }*/

    @Test
    public void denoTask1()
    {
        d.get("https://demo.automationtesting.in/Alerts.html");
        d.findElement(By.xpath("//a[text()=\"Alert with OK & Cancel \"]")).click();
        d.findElement(By.xpath("//button[text()=\"click the button to display a confirm box \"]")).click();
        //d.switchTo().alert().accept();
    }
}

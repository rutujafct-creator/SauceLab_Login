
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class DemoMouseOver extends Setup
{
   @Test(priority = 2)
    public void mouseAction()
    {
       d.get("https://vinothqaacademy.com/");
        Actions act = new Actions(d);
        WebElement self = d.findElement(By.xpath("(//a[text()=\"Self Paced Video Course\"])[2]"));
        WebElement about = d.findElement(By.xpath("(//a[text()=\"About Me & Feedback\"])[2]"));

        //act.moveToElement(self).build().perform();
        act.moveToElement(self).moveToElement(about).build().perform();

    }

   @Test(priority = 3)
    public void rightClick() throws InterruptedException {
        d.get("https://vinothqaacademy.com/mouse-event/");

        JavascriptExecutor js =(JavascriptExecutor)d;
        js.executeScript("window.scrollTo(0,document.body.scrollHeight);");
        Thread.sleep(3000);
        Actions a = new Actions(d);
        WebElement rt = d.findElement(By.xpath("//button[@id=\"rightclick\"]"));
        a.contextClick(rt).perform();

    }

   @Test(priority = 4)
    public void dbClick() throws InterruptedException {
        d.get("https://vinothqaacademy.com/mouse-event/");

        JavascriptExecutor js =(JavascriptExecutor)d;
        js.executeScript("window.scrollTo(0,document.body.scrollHeight);");
        Thread.sleep(3000);

        Actions an = new Actions(d);
        WebElement dClick = d.findElement(By.xpath("//button[@id=\"dblclick\"]"));
        an.doubleClick(dClick).perform();
    }

    @Test(priority = 1)
    public void dragDrop()
    {
        d.get("https://testautomationcentral.com/demo/drag_and_drop.html");
        Actions at = new Actions(d);

        WebElement s = d.findElement(By.xpath("//div[@id=\"draggable\"]"));
        WebElement t = d.findElement(By.xpath("//div[@id=\"droppable\"]"));
        at.dragAndDrop(s,t).perform();
    }
}

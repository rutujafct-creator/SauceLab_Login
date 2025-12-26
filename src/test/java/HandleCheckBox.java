import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import java.util.List;

public class HandleCheckBox extends Setup
{
   @Test
    public void checkBox()
   {
        d.get("https://testautomationpractice.blogspot.com/");

        JavascriptExecutor js = (JavascriptExecutor) d;
        WebElement country = d.findElement(By.xpath("//label[text()=\"Address:\"]"));
        js.executeScript("arguments[0].scrollIntoView(true);",country);

       // d.findElement(By.xpath("//input[@id=\"tuesday\"]")).click();

        List <WebElement> options = d.findElements(By.xpath("//input[@class=\"form-check-input\" and @type=\"checkbox\"]"));

       /* for(int i=0; i<options.size(); i++)
        {
            options.get(i).click();
        } */

      /*  for(WebElement cb : options)
        {
            cb.click();
        } */

        //select 1-3 checkboxes
       /* for(int i=0; i<3; i++)
        {
            options.get(i).click();
        } */

        //select last 3
      /* for(int i=4; i<7; i++)
       {
           options.get(i).click();
       } */

       //middle of 3
       for(int i=3; i<6; i++)
       {
           options.get(i).click();
       }
    }
}

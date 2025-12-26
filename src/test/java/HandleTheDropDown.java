import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class HandleTheDropDown
{
    WebDriver d;
    @BeforeMethod
    public void demoSet()
    {
        d = new ChromeDriver();
    }
    @Test
    public void testDropdown()
    {
        d.get("https://blazedemo.com/");
        Select s = new Select(d.findElement(By.xpath("//select[@name=\"fromPort\"]")));
        s.selectByVisibleText("Philadelphia");

    }
    @AfterMethod
    public void appClose()
    {
      // d.close();
    }
}

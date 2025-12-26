import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class DropDown extends Setup
{
    @Test
    public void testDrp()
    {
        d.get("https://blazedemo.com/");
        Select s = new Select(d.findElement(By.xpath("//select[@name=\"fromPort\"]")));
        s.selectByVisibleText("Philadelphia");
    }
}

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;

public class TestScreenshot extends Setup
{
    @Test
    public void demoScreenshot() throws IOException {
        d.get("https://www.amazon.in/");
        // interface
        TakesScreenshot ts = (TakesScreenshot) d;

        //method
        File f = ts.getScreenshotAs(OutputType.FILE);

        // Path of file
        File f1 = new File("C:\\DemoScrShoot\\shoot.png");

        // visible your screenshot in respective file
        FileHandler.copy(f,f1);

    }
}

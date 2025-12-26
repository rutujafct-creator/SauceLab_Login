import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class HardVsSoftAssertion
{
    @Test
    public void testHardAssertion()
    {
        System.out.println("testing...");
        System.out.println("Automation testing");

        Assert.assertEquals("Homepage", "Homepage");

        System.out.println("testing..******.");
        System.out.println("Automation testing******");

    }

    @Test
    public void testSoftAssertion()
    {
        System.out.println("Soft testing...");
        System.out.println("Soft Automation testing");

        SoftAssert sa = new SoftAssert();
        sa.assertEquals("Homepage", "Homepage");

        System.out.println("Soft testing..******.");
        System.out.println("Soft Automation testing******");

        sa.assertAll(); // mandatory

    }
}

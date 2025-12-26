import org.testng.annotations.Test;

public class DemoAssertion
{
    @Test
    public void testTitle()
    {
        String exe_title ="Opencart";
        String act_title ="Opencart";

        if(exe_title.equals(act_title))
        {
            System.out.println("Test passed");
        }
        else
        {
            System.out.println("Test failed");
        }
    }
}

package ddf;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class ddfExecuteScript
{
    WebDriver driver;
    @BeforeMethod
    public void setUp()
    {
        driver = new ChromeDriver();
    }

    @Test
    public void demoCheck() throws IOException, InterruptedException {
        //create a object of file class to open excel file
        File excel = new File("C:\\Selenium\\ExcelFileTest.xlsx");

        // create a object of fileInputStream
        FileInputStream objFile = new FileInputStream(excel);

        // workbook--> sheet--> row--> cells
        // create a object of XSSFWorkbook to handle file
        XSSFWorkbook wb = new XSSFWorkbook(objFile);

        // create a object of sheet
        // XSSFSheet sheet = wb.getSheetAt(0);
        XSSFSheet sheet = wb.getSheet("ReadData");

        //create a object of row
        // total row count in sheet
        // XSSFRow r = new XSSFRow(sheet);
        int rowCount = sheet.getLastRowNum()+1;

        // for cells
        // get total cell count in row

        int totalCell = sheet.getRow(0).getLastCellNum();

        //nested for loop
        // create a outer for loop for row
        for(int currentRow =2; currentRow < rowCount; currentRow++ )
        {
            driver.get("https://www.saucedemo.com/");

            Thread.sleep(3000);

            String uName = sheet.getRow(currentRow).getCell(0).toString();
            driver.findElement(By.xpath("//input[@id=\"user-name\"]")).sendKeys(uName);

            String pWord = sheet.getRow(currentRow).getCell(1).toString();
            driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys(pWord);

            driver.findElement(By.xpath("//*[@type=\"submit\"]")).click();

        }
        wb.close();
    }
    @AfterMethod
    public void closeMethod()
    {
        //driver.close();
    }
}

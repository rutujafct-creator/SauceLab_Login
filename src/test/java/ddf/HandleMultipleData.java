package ddf;

import org.apache.poi.ss.formula.functions.T;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

import java.io.*;

public class HandleMultipleData extends SourceClass
{
   @Test
    public void execute() throws IOException, InterruptedException {
       driver.get("https://www.saucedemo.com/");
       File excel = new File("C:\\Selenium\\ExcelFileTest.xlsx");

       FileInputStream objFile = new FileInputStream(excel);

       XSSFWorkbook wb = new XSSFWorkbook(objFile);

       XSSFSheet sheet = wb.getSheet("ReadData");

       int rowCount = sheet.getLastRowNum();

       int totalCell = sheet.getRow(0).getLastCellNum();

       for(int currentRow =1; currentRow <= rowCount; currentRow++)
       {
           String userName = sheet.getRow(currentRow).getCell(0).toString();

           String passWord = sheet.getRow(currentRow).getCell(1).toString();

           System.out.println(userName);
           System.out.println(passWord);
           System.out.println("===========================================");

           driver.findElement(By.xpath("//input[@id=\"user-name\"]")).clear();
           driver.findElement(By.xpath("//input[@id=\"user-name\"]")).sendKeys(userName);

           driver.findElement(By.xpath("//*[@id=\"password\"]")).clear();
           driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys(passWord);

           driver.findElement(By.xpath("//*[@type=\"submit\"]")).click();
           Thread.sleep(2000);
           //driver.switchTo().alert().accept();

           try
           {
               driver.findElement(By.xpath("//button[@id=\"react-burger-menu-btn\"]")).click();
               Thread.sleep(2000);

               driver.findElement(By.xpath("//a[text() =\"Logout\"]")).click();
               Thread.sleep(2000);

               System.out.println("login may have passesd for : "+userName);
               sheet.getRow(currentRow).createCell(2).setCellValue("passed");
           }
           catch (Exception e)
           {
               System.out.println("login may have failed for : "+userName);
               sheet.getRow(currentRow).createCell(2).setCellValue("failed");
           }


       }

       FileOutputStream os = new FileOutputStream("C:\\Selenium\\ExcelFileTest.xlsx");
       wb.write(os);
       wb.close();


   }
}

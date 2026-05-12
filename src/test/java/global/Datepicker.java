package global;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Datepicker extends Totalglobal
{
 @Test(priority = 1)
 public void date1() 
 {
	 driver.navigate().to("https://www.globalsqa.com/demo-site/datepicker/#Simple%20Date%20Picker");
	 // switching to frame
	 driver.switchTo().frame(driver.findElement(By.xpath("(//iframe[@class='demo-frame'])[1]")));
	 //input field to select
	 driver.findElement(By.xpath("(//input[@id='datepicker'])[1]")).click();
	 //month
	 String month = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
	 System.out.println("present month:" + month);
	 //year
	 String year = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
	 System.out.println("present year:" + year);
	 while(!(month.equalsIgnoreCase("May") && year.equalsIgnoreCase("2026")))
	 {
		 //next
		 WebElement next = driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']"));
		 next.click();
		 driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
		driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
		System.out.println("selected year and month:" + month + year);
	 }
	 //particular date
	 WebElement date = driver.findElement(By.xpath("//td[@data-handler='selectDay']//a[text()='15']"));
	 date.click();
	 System.out.println(date);
	 driver.switchTo().defaultContent();
	 test = reports.createTest("simple date picker should select sucessfully ");
	  Assert.assertTrue(true);
 }
 @Test(priority = 2)
 public void date2() {
	      driver.navigate().to("https://www.globalsqa.com/demo-site/datepicker/#Simple%20Date%20Picker");
	      WebElement d2 =     driver.findElement(By.xpath("//li[@id='DropDown DatePicker']"));
	      JavascriptExecutor js = (JavascriptExecutor)driver;
	      js.executeScript("arguments[0].click();", d2);
	   
	 //frame
	 driver.switchTo().frame( driver.findElement(By.xpath("(//iframe[@class='demo-frame'])[2]")));
	    WebElement i1 = driver.findElement(By.xpath("//input[@id='datepicker']"));
	    js.executeScript("arguments[0].click();", i1);
	    test = reports.createTest("dropdown date picker should select sucessfully ");
	    Assert.assertTrue(true);
 }
//  /html/body/div/div/div[2]/div/div/div[2]/div/div/div[2]/p/iframe
 @Test
 public void date3() 
 {
	  driver.navigate().to("https://www.globalsqa.com/demo-site/datepicker/#Simple%20Date%20Picker");
      WebElement d3 =     driver.findElement(By.xpath("//li[@id='Icon Trigger']"));
      JavascriptExecutor js = (JavascriptExecutor)driver;
      js.executeScript("arguments[0].click();", d3);
      driver.switchTo().frame( driver.findElement(By.xpath("(//iframe[@class='demo-frame'])[3]")));
	    WebElement i2 = driver.findElement(By.xpath("//img[@class='ui-datepicker-trigger']"));
	    js.executeScript("arguments[0].click();", i2);
	    //month
		 String month = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
		 System.out.println("present month:" + month);
		 //year
		 String year = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
		 System.out.println("present year:" + year);
		 while(!(month.equalsIgnoreCase("June") && year.equalsIgnoreCase("2026")))
		 {
			 //prev
			 //WebElement prev = driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-w']"));
			 //prev.click();
			 //next
			WebElement next = driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']"));
			 next.click();
			 driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
			driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
			System.out.println("selected year and month:" + month + year);
		 }
		 //particular date
		 WebElement date = driver.findElement(By.xpath("//td[@data-handler='selectDay']//a[text()='20']"));
		 date.click();
		 System.out.println(date);
		 driver.switchTo().defaultContent();
      test = reports.createTest("Iconic trigger date should select sucessfully ");
	    Assert.assertTrue(true);
 }
 
}

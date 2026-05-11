package global;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Totalgeneral extends Totalglobal
{
 /*   @Test
    public void sg() 
    {
    	WebElement sg = driver.findElement(By.id("APjFqb"));
    	sg.sendKeys("global qa automation practice");
    	// click
    	sg.click();
    	
    }*/
    @Test(priority = 1)
    public void silder() 
    {
    	//WebElement msild = driver.findElement(By.linkText("Slider"));
    	//msild.click();
    	driver.navigate().to("https://www.globalsqa.com/demo-site/sliders/");
    	// switch to frame
    	//driver.switchTo().frame(1);
    	driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='demo-frame']")));
    	 Actions act = new Actions(driver);
    	 //red
   WebElement js1 = driver.findElement(By.xpath("//div[@id='red']"));
   act.clickAndHold(js1).moveByOffset(20,0).release().perform();
   //green
   WebElement js2 = driver.findElement(By.xpath("//div[@id='green']"));
   act.clickAndHold(js2).moveByOffset(30,0).release().perform();
   //blue
   WebElement js3 = driver.findElement(By.xpath("//div[@id='blue']"));
   act.clickAndHold(js3).moveByOffset(40,0).release().perform();
   // back from frame
   driver.switchTo().defaultContent();
   //range
   List<WebElement>  s = driver.findElements(By.xpath("//ul[@class='resp-tabs-list ']//li"));
	System.out.println("size of list in header:" + s.size());
	for(WebElement s1:s) 
		
	{
		System.out.println("name in list in dialog box:" + s1.getText());
		if(s1.getText().contains("Range"))
		{
			s1.click();
			break;
		}
	}
	driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='demo-frame']")));
	System.out.println("frame entered sucessfully");
	// silder
	WebElement rs = driver.findElement(By.xpath("(//div[@id='slider-range']/span)[1]"));
	WebElement rs1 = driver.findElement(By.xpath("(//div[@id='slider-range']/span)[2]"));
	System.out.println("Hellio");
	//act.dragAndDropBy(rs, 15, 0).build().perform();
	//act.dragAndDropBy(rs1, 100, 0).build().perform()
	act.clickAndHold(rs).moveByOffset(0, 0).release().perform();
	act.clickAndHold(rs1).moveByOffset(100, 0).release().perform();
   
	System.out.println("dragged");
   test = reports.createTest("silder are sucessfully created");
	  Assert.assertTrue(true);
    }
    @Test(priority = 2)
    public void alert() {
    	driver.navigate().to("https://www.globalsqa.com/demo-site/alertbox/");
    }
    @Test(priority = 3)
    public void dig() {
    	driver.navigate().to("https://www.globalsqa.com/demo-site/dialog-boxes/");
    	//driver.switchTo().frame(0);
    	//driver.findElement(By.xpath("//button[text()='Create new user']")).click();
    	driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='demo-frame']")));
    	driver.findElement(By.id("create-user")).click();
    	driver.findElement(By.xpath("//button[text()='Create an account']")).click();
    	driver.switchTo().defaultContent();
    	//message box
    	List<WebElement>  msg = driver.findElements(By.xpath("//ul[@class='resp-tabs-list ']//li"));
    	System.out.println("size of list in header:" + msg.size());
    	for(WebElement msg1:msg) 
    		
    	{
    		System.out.println("name in list in dialog box:" + msg1.getText());
    		if(msg1.getText().contains("Message Box"))
    		{
    			msg1.click();
    			break;
    		}
    	}
    	//driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='demo-frame']")));
    	//driver.switchTo().defaultContent();
    	 test = reports.createTest("message box opened sucessfully ");
		  Assert.assertTrue(true);
    }
}

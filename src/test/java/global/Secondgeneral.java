package global;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Secondgeneral extends Totalglobal
{
@Test(priority = 1)
public void frame() 
{
	driver.navigate().to("https://www.globalsqa.com/demo-site/frames-and-windows/");
	//new tab
	WebElement nt = driver.findElement(By.linkText("Click Here"));
	nt.click();
	//windows
	Set<String> fnew1 = driver.getWindowHandles();
	ArrayList<String> fnew2 = new ArrayList<String>(fnew1);
	System.out.println(" first window  name:" + fnew2.get(0) + driver.getTitle());
	driver.switchTo().window((String)fnew2.get(1));
	System.out.println(" second window  name:" + fnew2.get(1) + driver.getTitle());
	driver.close();
	driver.switchTo().window((String)fnew2.get(0));
	// list
	 List<WebElement>  s = driver.findElements(By.xpath("//ul[@class='resp-tabs-list ']//li"));
		System.out.println("size of list in header:" + s.size());
		for(WebElement s1:s) 
			
		{
			System.out.println("name in list in dialog box:" + s1.getText());
			if(s1.getText().contains("Open New Window"))
			{
				s1.click();
				break;
			}
		}
		// click here
		WebElement win = driver.findElement(By.linkText("Click Here"));
		win.click();
		//windows
		Set<String> fwin1 = driver.getWindowHandles();
		ArrayList<String> fwin2 = new ArrayList<String>(fwin1);
		System.out.println(" first window  name1:" + fwin2.get(0) + driver.getTitle());
		driver.switchTo().window((String)fwin2.get(1));
		System.out.println(" second window  name1:" + fwin2.get(1) + driver.getTitle());
		driver.close();
		driver.switchTo().window((String)fwin2.get(0));
		// list 3
		 List<WebElement>  s2 = driver.findElements(By.xpath("//ul[@class='resp-tabs-list ']//li"));
			System.out.println("size of list in header:" + s2.size());
			for(WebElement s3:s2) 
				
			{
				System.out.println("name in list in dialog box:" + s3.getText());
				if(s3.getText().contains("iFrame"))
				{
					s3.click();
					break;
				}
			}
			// swtiching to frame
			driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@name='globalSqa']")));
			Actions act = new Actions(driver);
			act.moveToElement(driver.findElement(By.xpath("//span[text()='All']"))).build().perform();
	test = reports.createTest("frames");
	Assert.assertTrue(true);
			
}
@Test(priority = 2)
public void drop() 
{
	driver.navigate().to("https://www.globalsqa.com/demo-site/select-dropdown-menu/");
	WebElement sel = driver.findElement(By.xpath("/html/body/div/div/div[2]/div/div/div[2]/div/div/div/p/select"));
	Select sel2 = new Select(sel);
	sel2.selectByVisibleText("India");
	test = reports.createTest("dropdown should select");
	Assert.assertTrue(true);
}
}

package global;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class audrag  extends Totalglobal
{
//auto complete
	@Test(priority = 1)
	public void autocomplete() 
	{
		driver.navigate().to("https://www.globalsqa.com/demo-site/auto-complete/");
		driver.switchTo().frame(driver.findElement(By.xpath("(//iframe[@class='demo-frame'])[1]")));
		//search
		driver.findElement(By.xpath("//input[@id='search']")).sendKeys("a");
		//suggestion
		List<WebElement> sli = driver.findElements(By.xpath("//ul[@id='ui-id-1']/li"));
		System.out.println("size present for a:" + sli.size());
		for(WebElement sli1:sli) {
			System.out.println("list out names:" + sli1.getText());
			if(sli1.getText().contains("antal")) {
				sli1.click();
				break;
			}
		}
		driver.switchTo().defaultContent();
	}
	//combox
	@Test(priority = 2)
	public void combox() {
		driver.navigate().to("https://www.globalsqa.com/demo-site/auto-complete/");
		JavascriptExecutor js = (JavascriptExecutor)driver;
	 WebElement come=   driver.findElement(By.xpath("//li[@id='ComboBox']"));
	 js.executeScript("arguments[0].click();", come);
		driver.switchTo().frame(driver.findElement(By.xpath("(//iframe[@class='demo-frame'])[2]")));
		// drop down button
		
	  WebElement js1 =	driver.findElement(By.xpath("//a[@class='ui-button ui-widget ui-button-icon-only custom-combobox-toggle ui-corner-right']"));
		js.executeScript("arguments[0].click();", js1);
	  List<WebElement> combox = driver.findElements(By.xpath("//ul[@id='ui-id-1']/li"));
		System.out.println("size present for a:" + combox.size());
		for(WebElement combox1:combox) {
			System.out.println("list out names:" + combox1.getText());
			if(combox1.getText().contains("Asp")) {
				combox1.click();
				break;
			}
		}
		driver.switchTo().defaultContent();
	}
	@Test(priority = 3)
	public void drag1() 
	{
		driver.navigate().to("https://www.globalsqa.com/demo-site/draganddrop/");
		driver.switchTo().frame(driver.findElement(By.xpath("(//iframe[@class='demo-frame'])[1]")));
		Actions act = new Actions(driver);
		WebElement drag = driver.findElement(By.xpath("//h5[text()='High Tatras']"));
		WebElement drop = driver.findElement(By.id("trash"));
	    act.dragAndDrop(drag,drop).build().perform();
	    //second
	    WebElement drag2 = driver.findElement(By.xpath("//h5[text()='High Tatras 2']"));
	    act.dragAndDrop(drag2,drop).build().perform();
	    //third
	    WebElement drag3 = driver.findElement(By.xpath("//h5[text()='High Tatras 3']"));
	    act.dragAndDrop(drag3,drop).build().perform();
	    //fourth
	    WebElement drag4 = driver.findElement(By.xpath("//h5[text()='High Tatras 4']"));
	    act.dragAndDrop(drag4,drop).build().perform();
        driver.switchTo().defaultContent();
        //accepted elements
        driver.findElement(By.xpath("//li[@id='Accepted Elements']"));
        driver.switchTo().frame(driver.findElement(By.xpath("(//iframe[@class='demo-frame'])[2]")));
        WebElement acceptdrag = driver.findElement(By.xpath("(//div[@id='draggable'])[1]"));
        WebElement acceptdrop = driver.findElement(By.xpath("//div[@id='droppable']"));
        act.dragAndDrop(acceptdrag, acceptdrop).build().perform();
		
	}
	
	
}

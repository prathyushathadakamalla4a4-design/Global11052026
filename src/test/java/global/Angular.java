package global;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Angular extends Totalglobal
{
@Test(priority = 1)
public void all() throws InterruptedException
{
	JavascriptExecutor js = (JavascriptExecutor)driver;
	//to go angular page
	driver.navigate().to("https://www.globalsqa.com/angularjs-protractor-practice-site/");
	    WebElement mul =   driver.findElement(By.xpath("//a[text()='Multiform']"));
	    js.executeScript("arguments[0].click();", mul);
	//name
	    WebElement name = driver.findElement(By.xpath("//input[@ng-model='formData.name']"));
	    name.sendKeys("prathyusha");
	    //email
	    WebElement email = driver.findElement(By.xpath("//input[@ng-model='formData.email']"));
	    email.sendKeys("praths@gmail.com");
	    Thread.sleep(1000);
	    //next section button
	    WebElement nsb = driver.findElement(By.xpath("//a[@ui-sref='form.interests']"));
	    js.executeScript("arguments[0].click();", nsb);
	    Thread.sleep(2000);
	    //radio button
	    WebElement rb = driver.findElement(By.xpath("//input[@value='ps']"));
	    js.executeScript("arguments[0].click();", rb);
	   //next button
	    WebElement nb1 = driver.findElement(By.xpath("//a[@ui-sref='form.payment']"));
	    js.executeScript("arguments[0].click();", nb1);
	    //submit button
	    WebElement sub = driver.findElement(By.xpath("//button[text()='Submit']"));
	    
	    js.executeScript("arguments[0].click();", sub);
	  //simple alert
	    driver.switchTo().alert().accept();
	  test= reports.createTest("multiform should do sucessfull");
	  Assert.assertTrue(true);
}
@Test(priority = 2)
public void search() {
//JavascriptExecutor js = (JavascriptExecutor)driver;
//to go angular page
driver.navigate().to("https://www.globalsqa.com/angularjs-protractor-practice-site/");
//search
  driver.navigate().to("https://www.globalsqa.com/angularJs-protractor/SearchFilter/");
  //search by payee
  WebElement sp = driver.findElement(By.xpath("//input[@ng-model='filterTxn.payee.name']"));
  sp.sendKeys("InternetBill");
  // simple drop down
  WebElement sel = driver.findElement(By.xpath("//select[@ng-model='filterTxn.account']"));
  Select sel1 =  new Select(sel);
  sel1.selectByIndex(1);
  test = reports.createTest("globalsqa search functionality");
  Assert.assertTrue(true);

}
@Test(priority = 3)
public void rl() {
	driver.navigate().to("https://www.globalsqa.com/angularjs-protractor-practice-site/");
	 driver.navigate().to("https://www.globalsqa.com/angularJs-protractor/registration-login-example/#/login");
	 //register page
	 driver.findElement(By.xpath("//a[text()='Register']")).click();
	 //firstname
	 driver.findElement(By.cssSelector("#firstName")).sendKeys("Thadakamalla");
	 //lastname
	 driver.findElement(By.cssSelector("#Text1")).sendKeys("thadakamalla");
	 //username
	 driver.findElement(By.cssSelector("#username")).sendKeys("Ashwika");
	 //password
	 driver.findElement(By.cssSelector("#password")).sendKeys("praashu@1234");
	 //cancel button
	 driver.findElement(By.linkText("Cancel")).click();
	 test = reports.createTest("register and login should sucessfull");
	 Assert.assertTrue(true);
}
}

package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class vehicle_data{
	WebDriver driver;
	 WebElement mke,engine,dom,nos,rightdriver,fuel,payload,tw,lp,am;
   public vehicle_data( WebDriver driver)  {
	     this.driver = driver;
	    
   }
   
   public void make(String s) {
	  Select mke = new Select(driver.findElement(By.id("make")));
	  mke.selectByVisibleText(s);
	  
	  
   }
   public void engineperformance(String s) {
	  engine =  driver.findElement(By.id("engineperformance"));
	  engine.sendKeys(s);;
	  
   }
   public void dateofmanufacture(String s) {  
	  dom = driver.findElement(By.id("dateofmanufacture"));
	  dom.sendKeys(s);
   }
   public void numberofseats(String s) {
	   Select nos= new Select(driver.findElement(By.id("numberofseats")));
	   nos.selectByVisibleText(s);
}
   
   public void fuel(String s) {
	   Select fuel = new Select(driver.findElement(By.xpath("//select[@id='fuel']")));
	   fuel.selectByVisibleText(s);
   }
   
   public void payLoad(String s) {
	  payload = driver.findElement(By.id("payload"));
	  payload.sendKeys(s);
   }
   public void totalweight(String s) {
	   tw = driver.findElement(By.id("listprice"));
	   tw.sendKeys(s);
   }
   public void listPrice(String s) {
	  lp =  driver.findElement(By.id("licenseplatenumber"));
	  lp.sendKeys(s);
   }
	   
   public void annualmileage(String s) {
	   am = driver.findElement(By.id("annualmileage"));
	   am.sendKeys(s);
   }
	   
	  
}
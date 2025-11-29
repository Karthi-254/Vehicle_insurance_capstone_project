package pageObject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

import utility.Extent_reports;

public class homePage extends Extent_reports
{
	
	public static WebDriver driver;
	
    public homePage(WebDriver driver1)
    {
		driver = driver1;
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	 }     
	public void  camporpage() {
	    	 driver.get("https://sampleapp.tricentis.com/101/app.php");
	         WebElement Campor =  driver.findElement(By.id("nav_camper"));
	         Campor.click(); 
	     }
	public void quit_driver(WebDriver driver) {
		driver.quit();
	}
	     
       
}

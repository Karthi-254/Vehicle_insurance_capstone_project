package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class insurant {
   WebDriver driver;
   WebElement firstname,lastname,dob,country,zip,occupation,hobbies;
   public insurant(WebDriver driver) 
   {
	   this.driver = driver;
   }
   public void firstname(String s) {
	   firstname =  driver.findElement(By.id("firstname"));
	   firstname.sendKeys(s);
   }
   public void lastname(String s) {
	   lastname = driver.findElement(By.id("lastname"));
	   lastname.sendKeys(s);
   }
   public void dateofbirth(String s) {
	   Select  dob = new Select(driver.findElement(By.id("birthdate")));
	   dob.selectByVisibleText(s);
   }
   public void  country (String s) {
	   Select country = new Select(driver.findElement(By.id("country")));
	   country.selectByVisibleText(s);
   }
   public void  zipcode (String s) {
	   zip = driver.findElement(By.id("zipcode"));
	   zip.sendKeys(s);
   }
   public void  occupation(String s) {
	   Select occupation = new Select(driver.findElement(By.id("occupation")));
	   occupation.selectByVisibleText(s);
   }
   public void  hobbies(String s) {
	   hobbies = driver.findElement(By.xpath("//*[@id=\"insurance-form\"]/div/section[2]/div[10]/p/label[1]/span"));
	   hobbies.click();
	   
   }
}

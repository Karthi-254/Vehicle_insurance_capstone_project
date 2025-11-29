package stepdefinition;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import pageObject.homePage;
import pageObject.insurant;
import utility.Extent_reports;

public class tc5_insurantinvalid extends Extent_reports {
	WebDriver driver;
	homePage home;
	insurant insur;
	@Given("user is in  insurant data using invalid data")
	public void user_is_in_insurant_data_using_invalid_data() {
		driver = new EdgeDriver();
		   home = new homePage(driver);
		   home.camporpage();
		   tests = reports.startTest("Test4");
	}
	@When("user enter invalid firstname")
	public void user_enter_invalid_firstname() {
	   
	}
	@When("user enter invalid lastname")
	public void user_enter_invalid_lastname() {
	    
	}
	@When("user enter invalid dateofbirth")
	public void user_enter_invalid_dateofbirth() {
	    
	}
	@When("user enter invalid country")
	public void user_enter_invalid_country() {
	   
	}
	@When("user enter invalid zipcode")
	public void user_enter_invalid_zipcode() {
	   
	}
}

package stepdefinition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import com.relevantcodes.extentreports.LogStatus;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObject.homePage;
import pageObject.insurant;
import pageObject.vehicle_data;
import utility.Extent_reports;

public class tc4_insurantdata extends Extent_reports {
	
	WebDriver driver;
	homePage home;
	insurant insur;
	
	@Given("user is in  insurant data using valid data")
	public void user_is_in_insurant_data_using_valid_data() {
		driver = new EdgeDriver();
		   home = new homePage(driver);
		   home.camporpage();
		   tests = reports.startTest("Test4");
	}
	@When("user enter valid firstname")
	public void user_enter_valid_firstname(){
	    insur = new insurant(driver);
		insur.firstname("Karthika");	
	}

	@When("user enter validlastname")
	public void user_enter_validlastname() {
	    insur.lastname("Velumani");
	}

	@When("user enter valid dateofbirth")
	public void user_enter_valid_dateofbirth() {
	    insur.dateofbirth("25/02/2004");
	}

	@When("user enter valid country")
	public void user_enter_valid_country() {
	    insur.country("India");
	}

	@When("user enter valid zipcode")
	public void user_enter_valid_zipcode() {
	    insur.zipcode("67786");
	}

	@When("user enter occupation")
	public void user_enter_occupation() {
	   insur.occupation("Business"); 
	}

	@When("user enter hobbies")
	public void user_enter_hobbies() {
	    insur.hobbies("Speeding");
	}

	@Then("System navigate to product next product module")
	public void system_navigate_to_product_next_product_module() {
		tests.log(LogStatus.PASS, "test 4 pass");
		System.out.println("Users entered valid input insurant data");
	}
}

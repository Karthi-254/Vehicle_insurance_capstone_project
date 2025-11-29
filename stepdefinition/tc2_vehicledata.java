package stepdefinition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

import com.relevantcodes.extentreports.LogStatus;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObject.homePage;
import pageObject.vehicle_data;
import utility.Extent_reports;
public class tc2_vehicledata  extends Extent_reports {
	WebDriver driver;
	homePage home;
	vehicle_data data;
	@Given("user is in Vehicle data page")
	public void user_is_in_vehicle_data_page() {
	   driver = new EdgeDriver();
	   home = new homePage(driver);
	   home.camporpage();
	   tests = reports.startTest("Test2");
	     
	}

	@When("User select make")
	
	public void user_select_make() throws InterruptedException {
	  data = new vehicle_data(driver);
	  data.make("Audi");
	  Thread.sleep(3000);
	}

	@When("enter valid Engine Performance")
	public void enter_valid_engine_performance() {
	   data.engineperformance("2500");
	}

	@When("select valid date of manufactor")
	public void select_valid_date_of_manufactor() {
	   data.dateofmanufacture("25/4/2025");
	}

	@When("select number of seat")
	public void select_number_of_seat() {
	    data.numberofseats("9");
	}
	@When("select fueltype")
	public void select_fueltype() {
		data.fuel("Petrol");
	}
	   
	@When("enter valid payload")
	public void enter_valid_payload() {
		data.payLoad("2000");
	}
	@When("enter valid total weight")
	public void enter_valid_total_weight() {
		data.totalweight("7000");
	    }
	@When("enter valid list price")
	public void enter_valid_list_price() {
		data.listPrice("5,00,000");
	    }
	@When("enter valid Annual Mileage")
	public void enter_valid_annual_mileage() {
		data.annualmileage("30");
	    }
	

	@When("click next with valid data")
	public void click_next_with_valid_data() {
	   driver.findElement(By.id("nextenterinsurantdata")).click();
	}

	@Then("System navigate to next module")
	public void system_navigate_to_next_module() {
		 tests.log(LogStatus.PASS, "test 2 pass");
		System.out.println("Users entered valid input vehicle data");
	}

	

	
}
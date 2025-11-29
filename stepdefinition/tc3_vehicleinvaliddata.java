package stepdefinition;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.devtools.v140.page.model.Screenshot;
import org.openqa.selenium.edge.EdgeDriver;

import com.relevantcodes.extentreports.LogStatus;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObject.homePage;
import pageObject.vehicle_data;
import utility.Extent_reports;
import utility.screenshot;

public class tc3_vehicleinvaliddata extends Extent_reports {

	WebDriver driver;
	homePage home;
	vehicle_data data;
	screenshot screen = new screenshot();
	
	@Given("user is in  Vehicle invalid data page")
	public void user_is_in_vehicle_invalid_data_page() {
		driver = new EdgeDriver();
		   home = new homePage(driver);
		   home.camporpage();
		   tests = reports.startTest("Test3"); 
	}
	@When("User select invalid_make")
	public void user_select_invalid_make() {
		data = new vehicle_data(driver);
		  data.make("Audi");
	}

	@When("enter invalid Engine Performance")
	public void enter_invalid_engine_performance() {
	   data.engineperformance("-2500");
	}

	@When("select invalid date of manufactor")
	public void select_invalid_date_of_manufactor() {
	   data.dateofmanufacture("2025/25/4");
	}

	@When("select invalid number of seat")
	public void select_invalid_number_of_seat() {
	    data.numberofseats("1");
	}
	@When("select invalid fueltype")
	public void select_fueltype() {
		data.fuel("Other");
	}
	   
	@When("enter invalid payload")
	public void enter_invalid_payload() {
		data.payLoad("-20");
	}
	@When("enter invalid total weight")
	public void enter_invalid_total_weight() {
		data.totalweight("-70");
	    }
	@When("enter invalid list price")
	public void enter_invalid_list_price() {
		data.listPrice("50");
	    }
	@When("enter invalid Annual Mileage")
	public void enter_invalid_annual_mileage() {
		data.annualmileage("-30");
	    }
	

	@When("click next with invalid data")
	public void click_next_with_invalid_data() {
	   driver.findElement(By.id("nextenterinsurantdata")).click();
	}

	@Then("System navigate to next module using invalid")
	public void system_navigate_to_next_module_using_invalid() throws IOException {
		screen.takescreenshot(driver);
		 tests.log(LogStatus.FAIL, "test 3 fail");
		System.out.println("Users entered invalid input  vehicle data");
	}

}



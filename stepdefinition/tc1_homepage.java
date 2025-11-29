package stepdefinition;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import com.relevantcodes.extentreports.LogStatus;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObject.homePage;
import utility.Extent_reports;

public class tc1_homepage extends Extent_reports{
	WebDriver driver;
	homePage home ;
	
	@Given("the user in the home page")
	public void the_user_in_the_home_page() {
		driver = new EdgeDriver();
		home = new homePage(driver);
		tests = reports.startTest("Test1");
		System.out.println("Launching Homepage of Tricentis Vehicle Insurance ");
				
	}
	
	@When("he launches the home page")
    public void he_launches_the_home_page() {
		System.out.println("Showing vehicle page with the link");
		
	}
	@Then("he should be able to click campor")
	public void he_should_be_able_to_click_campor() {
		System.out.println("Clicking campor page");
		home.camporpage();
	    tests.log(LogStatus.PASS, "test 1 pass");
	    driver.quit();
	}

}

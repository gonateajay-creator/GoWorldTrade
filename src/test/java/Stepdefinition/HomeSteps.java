package Stepdefinition;

import org.openqa.selenium.chrome.ChromeDriver;

import Pages.HomePage;
import Utilities.DriverFactory;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HomeSteps {

	ChromeDriver driver;
	HomePage home;
//	DriverFactory factory = new DriverFactory();
	
	@Given("user is on homepage")
	public void home() {
		
		DriverFactory factory = new DriverFactory();
		 driver = factory.setup();   
	     home = new HomePage(driver); 
		
	}
	
	@When("print title of home page")
	public void title_of_home_page() {
	   home.print_title_of_home_page();
	}

	@And("get another title of home page")
	public void another_title_() throws InterruptedException {
	   home.get_another_title_of_home_page();
	}

	@Then("driver close")
	public void driverclose() throws InterruptedException {
	    home.driver_close();
	}

	
}
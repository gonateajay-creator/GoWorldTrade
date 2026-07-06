package Stepdefinition;

import org.openqa.selenium.chrome.ChromeDriver;

import Pages.AboutPage;
import Utilities.DriverFactory;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AboutSteps {

	ChromeDriver driver;
	AboutPage about;
	DriverFactory factory=new DriverFactory();
	
	
	@Given("user is on about page")
	public void user_is_on_about_page() {
		
		 driver = factory.setup();   
	     about = new AboutPage(driver); 
		
	    about.about_page();
	}

	@When("click on about in navbar")
	public void click_on_about_in_navbar() {
	    about.click_on_about();
	}

	@And("print title of about page")
	public void print_title_of_about_page() throws InterruptedException {
	    about.title();
	}

	@And("print 1st card info")
	public void print_1st_card_info() throws InterruptedException {
	    about.print_1st_card();
	}

	@And("print 2nd card info")
	public void print_2nd_card_info() throws InterruptedException {
	    about.print_2nd_card();
	}

	@And("print 3rd card info")
	public void print_3rd_card_info() throws InterruptedException {
	    about.print_3rd_card();
	}

	@Then("info display succesfully")
	public void info_display_succesfully() {
	   about.info_display();
	}


}
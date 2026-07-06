package Stepdefinition;

import org.openqa.selenium.chrome.ChromeDriver;

import Pages.ServicePage;
import Utilities.DriverFactory;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ServiceSteps {

	ChromeDriver driver;

	ServicePage service;

	@Given("user is on services page")
	public void user_is_on_services_page() {

		DriverFactory factory = new DriverFactory();

		driver = factory.setup();

		service = new ServicePage(driver);

		service.services_page();
	}

	@When("user clicks on services navbar")
	public void user_clicks_on_services_navbar() throws InterruptedException {

		service.click_on_services_navbar();
	}

	@And("print services heading")
	public void print_services_heading() throws InterruptedException {

		service.print_services_heading();
	}

	@And("print product sourcing")
	public void print_import_service() throws InterruptedException {

		service.print_product_sourcing();
	}

	@And("print buyer support")
	public void print_export_service() throws InterruptedException {

		service. print_buyer_support();
	}

	@And("print logistics service")
	public void print_logistics_service() throws InterruptedException {

		service.print_logistics_service();
	}

	@And("print quality service")
	public void print_quality_service() throws InterruptedException {

		service.print_quality_service();
	}

	@Then("services displayed successfully")
	public void services_display_successfully() {

		service.services_display_successfully();
	}
}
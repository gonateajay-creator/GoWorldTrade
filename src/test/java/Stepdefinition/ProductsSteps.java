package Stepdefinition;

import org.openqa.selenium.chrome.ChromeDriver;

import Pages.ProductsPage;
import Utilities.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ProductsSteps {
	
	ChromeDriver driver;
	ProductsPage products;
	DriverFactory factory=new DriverFactory();

	
	@Given("user is on product page")
	public void user_is_on_product_page() {
	    driver=factory.setup();
	    products=new ProductsPage (driver);
	}

	@When("user click on product on navbar")
	public void user_click_on_product_on_navbar() throws InterruptedException {
	    products.click_on_product_on_navbar();
	}

	@When("click on marine products")
	public void click_on_marine_products() throws InterruptedException {
	    products.marine_products();
	}

	@When("click on showall")
	public void click_on_showall() throws InterruptedException {
	    products.showall();
	}

	@When("click on Crustaceans")
	public void click_on_crustaceans() throws InterruptedException {
	   products.crustaceans();
	}

	@When("click on Cephalopods")
	public void click_on_cephalopods() throws InterruptedException {
	    products.cephalopods();
	}

	@When("click on Fish")
	public void click_on_fish() throws InterruptedException {
	  products.fish();
	}

	@When("click on coffee and derivatives")
	public void click_on_coffee_and_derivatives() throws InterruptedException {
	    products.coffee_and_derivatives();
	}

	@When("click on Agriculture and processed Foods")
	public void click_on_agriculture_and_processed_foods() throws InterruptedException {
	    products.agriculture_and_processed_foods();;
	}

	@When("click on onion")
	public void click_on_onion() throws InterruptedException {
	    products.onion();
	}

	@When("again click on Agriculture and processed Foods")
	public void again_click_on_agriculture_and_processed_foods() throws InterruptedException {
	   products.again_click_on_agriculture();
	}

	@When("click on makhana")
	public void click_on_makhana() throws InterruptedException {
		products.makhana();
	}
	
	@When("click on spices")
	public void click_on_spices() throws InterruptedException {
	   products.spices();
	}

	@Then("navigate back")
	public void navigate_back() throws InterruptedException {
	    products.navigate();
	    products.close();
	}


}
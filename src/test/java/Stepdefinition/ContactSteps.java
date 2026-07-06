
package Stepdefinition;

import Pages.ContactPage;
import Utilities.DriverFactory;
import io.cucumber.java.en.*;

public class ContactSteps {

	DriverFactory df = new DriverFactory();

	ContactPage cp = new ContactPage(df.setup());

	
	@Given("user is on contact page")
	public void user_is_on_contact_page() {

		cp.contact_page();
	}

	
	@When("user clicks on contact navbar")
	public void user_clicks_on_contact_navbar() throws InterruptedException {

		cp.click_on_contact_on_navbar();
	}

	
	@When("user enters name")
	public void user_enters_name() throws InterruptedException {

		cp.enter_name();
	}

	
	@When("user enters email")
	public void user_enters_email() throws InterruptedException {

		cp.enter_email();
	}

	
	@When("user enters subject")
	public void user_enters_subject() throws InterruptedException {

		cp.enter_contact();
	}

	
	@When("user enters message")
	public void user_enters_message() throws InterruptedException {

		cp.enter_message();
	}

	
	@Then("verify send button")
	public void verify_send_button() throws InterruptedException {

		cp.verify_send_button();
		cp.close_driver();
	}
	

}
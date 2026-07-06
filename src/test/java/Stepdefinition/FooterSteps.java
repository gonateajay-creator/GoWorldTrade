// =============================
// FooterSteps.java
// =============================

package Stepdefinition;

import Pages.FooterPage;
import Utilities.DriverFactory;
import io.cucumber.java.en.*;

public class FooterSteps {

	DriverFactory df = new DriverFactory();

	FooterPage fp = new FooterPage(df.setup());

	
	@Given("user is on footer page")
	public void user_is_on_footer_page() {

		fp.footer_page();
	}

	
	@When("open contact page")
	public void open_contact_page() throws InterruptedException {

		fp.open_contact_page();
	}

	
	@When("verify footer text")
	public void verify_footer_text() throws InterruptedException {

		fp.verify_footer_text();
	}

	
	@When("verify quick links")
	public void verify_quick_links() throws InterruptedException {

		fp.verify_quick_links();
	}

	
	@When("verify services footer")
	public void verify_services_footer() throws InterruptedException {

		fp.verify_services_footer();
	}

	
	@Then("verify contact footer")
	public void verify_contact_footer() throws InterruptedException {

		fp.verify_contact_footer();
	}
	@And("click facebook logo")
	public void click_facebook_logo() throws InterruptedException {

		fp.click_facebook();
	}

	
	
	@And("click instagram logo")
	public void click_instagram_logo() throws InterruptedException {

		fp.click_instagram();
	}

	@And("click Telegram logo")
	public void click_telegram_logo() throws InterruptedException {
	fp.click_telegram();;
}
	
	@And("click linkedin logo")
	public void click_linkedin_logo() throws InterruptedException {

		fp.click_linkedin();
	}

	
	
	@And("click twitter logo")
	public void click_twitter_logo() throws InterruptedException {

		fp.click_twitter();
	}
	@And("click Youtube logo")
	public void click_youtube_logo() throws InterruptedException {
		fp.click_youtube();
	}
	
}
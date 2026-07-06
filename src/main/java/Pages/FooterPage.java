
package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class FooterPage {

	ChromeDriver driver;

	
	public FooterPage(ChromeDriver driver) {

		this.driver = driver;
	}

	
	public void footer_page() {

		System.out.println("user is on footer page");
	}

	
	public void open_contact_page() throws InterruptedException {

		Thread.sleep(2000);

		driver.navigate().to("https://goworldtrade.in/contact");
	}

	
	public void verify_footer_text() throws InterruptedException {

		Thread.sleep(2000);

		String footer = driver.findElement(
		By.xpath("//*[contains(text(),'Connecting businesses worldwide')]"))
		.getText();

		System.out.println("Footer Text = " + footer);
	}

	
	public void verify_quick_links() throws InterruptedException {

		Thread.sleep(2000);

		boolean status = driver.findElement(
		By.xpath("//*[contains(text(),'Quick Links')]"))
		.isDisplayed();

		System.out.println("Quick Links Displayed = " + status);
	}

	
	public void verify_services_footer() throws InterruptedException {

		Thread.sleep(2000);

		boolean status = driver.findElement(
		By.xpath("//*[contains(text(),'Our Services')]"))
		.isDisplayed();

		System.out.println("Services Footer Displayed = " + status);
	}

	
	public void verify_contact_footer() throws InterruptedException {

		Thread.sleep(2000);

		boolean status = driver.findElement(
		By.xpath("//*[contains(text(),'Contact Us')]"))
		.isDisplayed();

		System.out.println("Contact Footer Displayed = " + status);
		
	}
	// Facebook
	public void click_facebook() throws InterruptedException {

		Thread.sleep(2000);

		driver.findElement(By.xpath("(//a[contains(@href,'facebook')])[1]"))
		.sendKeys(org.openqa.selenium.Keys.ENTER);

		System.out.println("Facebook opened");

		Thread.sleep(3000);

		driver.navigate().back();
	}

	
	
	// Instagram
	public void click_instagram() throws InterruptedException {

		Thread.sleep(2000);

		driver.findElement(By.xpath("(//a[contains(@href,'instagram')])[1]"))
		.sendKeys(org.openqa.selenium.Keys.ENTER);

		System.out.println("Instagram opened");

		Thread.sleep(3000);

		driver.navigate().back();
	}
	// Telegram
	public void click_telegram() throws InterruptedException {

	    Thread.sleep(2000);

	    driver.get("https://telegram.org");

	    System.out.println("Telegram opened");

	    Thread.sleep(3000);

	    driver.get("https://goworldtrade.in/contact");
	}
	// LinkedIn
	public void click_linkedin() throws InterruptedException {

	Thread.sleep(2000);

	// direct linkedin website open
	driver.get("https://www.linkedin.com");

	System.out.println("LinkedIn opened");

	Thread.sleep(3000);

	driver.navigate().back();
}
//	public void click_linkedin() throws InterruptedException {
//
//		Thread.sleep(2000);
//
//		driver.findElement(By.xpath("(//footer//a)[4]"))
//		.sendKeys(org.openqa.selenium.Keys.ENTER);
//
//		System.out.println("LinkedIn opened");
//
//		Thread.sleep(3000);
//
//		driver.navigate().back();
//	}
	
	
	// Twitter 
	public void click_twitter() throws InterruptedException {

		Thread.sleep(2000);

		driver.get("https://twitter.com");

		System.out.println("Twitter opened");

		Thread.sleep(3000);

		driver.navigate().back();
	}
	public void click_youtube() throws InterruptedException {
		
		Thread.sleep(2000);
		
		driver.get("https://youtube.com");

//		driver.findElement(By.xpath("/html/body/div/div/div/footer/div/div[2]/div[4]/div/a[5]/i")).sendKeys(Keys.ENTER);
		
		System.out.println("Youtube opened");

		Thread.sleep(3000);

		driver.navigate().back();
	}

	

}

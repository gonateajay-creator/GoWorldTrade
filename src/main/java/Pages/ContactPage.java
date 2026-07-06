
package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ContactPage {

	ChromeDriver driver;

	
	public ContactPage(ChromeDriver driver) {
		this.driver = driver;
	}

	
	public void contact_page() {

		System.out.println("user is on contact page");
	}

	
	public void click_on_contact_on_navbar() throws InterruptedException {

		Thread.sleep(2000);

		driver.findElement(By.linkText("Contact")).click();
	}

	
	public void enter_name() throws InterruptedException {

		Thread.sleep(2000);

		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Ajay");
	}


	public void enter_email() throws InterruptedException {

		Thread.sleep(1000);

		driver.findElement(By.xpath("//input[@type='email']")).sendKeys("ajay@test.com");
	}


	public void enter_contact() throws InterruptedException {

		Thread.sleep(1000);

		driver.findElement(By.xpath("//*[@id=\"root\"]/div/div/section/div/div[2]/div[1]/div/form/div[3]/input")).sendKeys("9923256154");
	}
	
	public void enter_message() throws InterruptedException {

		Thread.sleep(1000);

		driver.findElement(By.xpath("//textarea")).sendKeys("Testing contact page");
	}

	
	// click send button
//	public void verify_send_button() throws InterruptedException {
//
//		Thread.sleep(2000);
//
//		boolean status = driver.findElement(
//		By.xpath("//*[@id=\"root\"]/div/div/section/div/div[2]/div[1]/div/form/button"))
//		.isDisplayed();
//
//		System.out.println("Send Button Displayed = " + status);
//	}
	public void verify_send_button() throws InterruptedException {

	    Thread.sleep(2000);

	    driver.findElement(
	        By.xpath("//*[@id=\"root\"]/div/div/section/div/div[2]/div[1]/div/form/button")
	    ).sendKeys(org.openqa.selenium.Keys.ENTER);

	    System.out.println("Send button clicked");
	    
	}
	public void close_driver() throws InterruptedException
	{
	    Thread.sleep(3000);

	    // alert handle kela
	    String alertmsg = driver.switchTo().alert().getText();

	    System.out.println("Alert Message = " + alertmsg);

	    driver.switchTo().alert().accept();

	    driver.close();
	}	
	
}
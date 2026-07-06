package Pages;

public class GetAQuotePage {

  ChromeDriver driver;
	public GetaQuotepage (ChromeDriver driver) {
		this.driver=driver;
	}
	
	public void get_a_quote_page() {
	    System.out.println("user is on get a quote page");
	}

	
	public void clicks_on_get_a_quote_on_navbar() {
	   driver.findElement(By.xpath("//*[@id=\"navbar-nav\"]/div/button")).click();
	}

	
	public void full_name() throws InterruptedException {
		Thread.sleep(2000);
		 driver.findElement(By.name("name")).sendKeys("Diksha");
	}

	
	public void email_address() {
	    driver.findElement(By.name("email")).sendKeys("diksha@gmail.com");
	}

	
	public void phone_number() {
	    driver.findElement(By.name("contact")).sendKeys("8976543245");
	}

	
	public void selects_product_category() {
	    Select sel=new Select(driver.findElement(By.id("sampleProduct")));
	    sel.selectByVisibleText("Spices");
	}

	public void enter_message_quote() {
	    driver.findElement(By.name("message")).sendKeys("Hello");
	}
	
	public void submit_button_of_getaquote() {
		//driver.findElement(By.xpath("/html/body/div[3]/div/div/form/div[2]/button[2]")).click();
		driver.findElement(By.xpath("//button[contains(text(),'Cancel')]")).click();   
	}
	
	public void request_should_be_submitted_successfully() {
	    System.out.println("submitted succesfully");
	    driver.close();
	}

}

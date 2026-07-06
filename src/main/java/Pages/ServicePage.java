package Pages;

import org.openqa.selenium.By;

import org.openqa.selenium.chrome.ChromeDriver;

public class ServicePage {

	ChromeDriver driver;

	public ServicePage(ChromeDriver driver) {
		this.driver = driver;
	}

	public void services_page() {
		System.out.println("user is on services page");
	}

	public void click_on_services_navbar() throws InterruptedException {

		Thread.sleep(1000);

		driver.findElement(By.linkText("Services")).click();

		System.out.println("Services navbar clicked");
	}

	public void print_services_heading() throws InterruptedException {

		Thread.sleep(2000);

		String heading = driver.findElement(
		By.xpath("//section[@id='services']//h2")).getText();
		

		System.out.println("Heading : " + heading);
	}

	public void print_product_sourcing() throws InterruptedException {

		Thread.sleep(2000);

		String title = driver.findElement(
		By.xpath("//*[@id=\"services\"]/div/div/div[1]/div/h5")).getText();
		

		System.out.println("Service 1 : " + title);

		String info = driver.findElement(
		By.xpath("//*[@id=\"services\"]/div/div/div[1]/div/p")).getText();

		System.out.println("Info : " + info);
	}

	public void print_buyer_support() throws InterruptedException {

		Thread.sleep(2000);

		String title = driver.findElement(
		By.xpath("//*[@id=\"services\"]/div/div/div[7]/div/h5")).getText();

		System.out.println("Service 2 : " + title);

		String info = driver.findElement(
		By.xpath("//*[@id=\"services\"]/div/div/div[7]/div/p")).getText();

		System.out.println("Info : " + info);
	}

	public void print_logistics_service() throws InterruptedException {

		Thread.sleep(2000);

		String title = driver.findElement(
		By.xpath("//*[@id=\"services\"]/div/div/div[5]/div/h5")).getText();

		System.out.println("Service 3 : " + title);

		String info = driver.findElement(
		By.xpath("//*[@id=\"services\"]/div/div/div[5]/div/p")).getText();

		System.out.println("Info : " + info);
	}

	public void print_quality_service() throws InterruptedException {

		Thread.sleep(2000);

		String title = driver.findElement(
		By.xpath("//*[@id=\"services\"]/div/div/div[2]/div/h5")).getText();

		System.out.println("Service 4 : " + title);

		String info = driver.findElement(
		By.xpath("//*[@id=\"services\"]/div/div/div[2]/div/p")).getText();

		System.out.println("Info : " + info);
	}

	public void services_display_successfully() {
		System.out.println("All services displayed successfully");
	}

	public void close_driver() throws InterruptedException {

		Thread.sleep(3000);

		driver.close();

		System.out.println("Driver closed");
	}
}
//package Pages;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.chrome.ChromeDriver;
//
//public class ProductsPage {
//
//	
//	ChromeDriver driver;
//	public ProductsPage (ChromeDriver driver) {
//		this.driver=driver;
//	}
//	
//	
//	
//	public void product_page() {
//	    System.out.println("user is on product page");
//	}
//
//	
//	public void click_on_product_on_navbar() throws InterruptedException {
//		Thread.sleep(1000);
//	    driver.findElement(By.linkText("Products")).click();
//	}
//
//	
//	public void marine_products() throws InterruptedException {
//		Thread.sleep(1000);
//	    driver.findElement(By.linkText("Marine Products")).click();
//	}
//
//	
//	public void showall() throws InterruptedException {
//		Thread.sleep(2000);
//	    driver.findElement(By.xpath("//*[@id=\"root\"]/div/div/div[2]/ul/li[1]/button")).click();
//	}
//
//
//	public void crustaceans() throws InterruptedException {
//		Thread.sleep(1000);
//	   driver.findElement(By.xpath("//*[@id=\"root\"]/div/div/div[2]/ul/li[2]/button")).click();
//	}
//
//	
//	public void cephalopods() throws InterruptedException {
//		Thread.sleep(1000);
//	    driver.findElement(By.xpath("//*[@id=\"root\"]/div/div/div[2]/ul/li[3]/button")).click();
//	}
//
//	
//	public void fish() throws InterruptedException {
//		Thread.sleep(1000);
//	  driver.findElement(By.xpath("//*[@id=\"root\"]/div/div/div[2]/ul/li[4]/button")).click();
//	}
//
//	
//	public void coffee_and_derivatives() throws InterruptedException {
//		Thread.sleep(2000);
//		driver.findElement(By.linkText("Products")).click();
//		Thread.sleep(1000);
//		driver.findElement(By.linkText("Coffee & Derivatives")).click();
//	}
//
//	
//	public void agriculture_and_processed_foods() throws InterruptedException {
//		Thread.sleep(2000);
//		driver.findElement(By.linkText("Products")).click();
//		Thread.sleep(1000);
//		driver.findElement(By.linkText("Agriculture & Processed Foods")).click();
//	}
//
//	
//	public void onion() throws InterruptedException {
//		Thread.sleep(2000);
//	    driver.findElement(By.linkText("Onion")).click();
//	}
//
//	
//	public void again_click_on_agriculture() throws InterruptedException {
//		Thread.sleep(2000);
//		driver.findElement(By.linkText("Products")).click();
//		Thread.sleep(2000);
//		driver.findElement(By.linkText("Agriculture & Processed Foods")).click();
//	}
//
//	
//	public void makhana() throws InterruptedException {
//		Thread.sleep(2000);
//		driver.findElement(By.linkText("Makhana")).click();
//	}
//	
//	
//	public void spices() throws InterruptedException {
//		Thread.sleep(2000);
//		driver.findElement(By.linkText("Products")).click();
//		Thread.sleep(1000);
//	   driver.findElement(By.linkText("Spices")).click();
//	}
//
//	
//	public void navigate() throws InterruptedException {
//		Thread.sleep(3000);
//	    driver.navigate().back();
//	}
//}

package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ProductsPage {

	ChromeDriver driver;

	public ProductsPage(ChromeDriver driver) {
		this.driver = driver;
	}

	public void product_page() {
		System.out.println("user is on product page");
	}

	public void click_on_product_on_navbar() throws InterruptedException {
		Thread.sleep(1000);
		driver.findElement(By.linkText("Products")).click();
	}

	public void marine_products() throws InterruptedException {
		Thread.sleep(1000);
		driver.findElement(By.linkText("Marine Products")).click();
	}

	public void showall() throws InterruptedException {

		Thread.sleep(2000);

		WebElement show =
		driver.findElement(By.xpath("//*[@id=\"root\"]/div/div/div[2]/ul/li[1]/button"));

		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("arguments[0].scrollIntoView(true);", show);

		Thread.sleep(1000);

		js.executeScript("arguments[0].click();", show);

		System.out.println("Show All clicked");
	}

	public void crustaceans() throws InterruptedException {

		Thread.sleep(2000);

		WebElement crust =
		driver.findElement(By.xpath("//*[@id=\"root\"]/div/div/div[2]/ul/li[2]/button"));

		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("arguments[0].scrollIntoView(true);", crust);

		Thread.sleep(1000);

		js.executeScript("arguments[0].click();", crust);

		System.out.println("Crustaceans clicked");
	}

	public void cephalopods() throws InterruptedException {

		Thread.sleep(2000);

		WebElement ceph =
		driver.findElement(By.xpath("//*[@id=\"root\"]/div/div/div[2]/ul/li[3]/button"));

		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("arguments[0].scrollIntoView(true);", ceph);

		Thread.sleep(1000);

		js.executeScript("arguments[0].click();", ceph);

		System.out.println("Cephalopods clicked");
	}

	public void fish() throws InterruptedException {

		Thread.sleep(2000);

		WebElement fish =
		driver.findElement(By.xpath("//*[@id=\"root\"]/div/div/div[2]/ul/li[4]/button"));

		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("arguments[0].scrollIntoView(true);", fish);

		Thread.sleep(1000);

		js.executeScript("arguments[0].click();", fish);

		System.out.println("Fish clicked");
	}

	public void coffee_and_derivatives() throws InterruptedException {

		Thread.sleep(2000);

		driver.findElement(By.linkText("Products")).click();

		Thread.sleep(1000);

		driver.findElement(By.linkText("Coffee & Derivatives")).click();

		System.out.println("Coffee clicked");
	}

	public void agriculture_and_processed_foods() throws InterruptedException {

		Thread.sleep(2000);

		driver.findElement(By.linkText("Products")).click();

		Thread.sleep(1000);

		driver.findElement(By.linkText("Agriculture & Processed Foods")).click();

		System.out.println("Agriculture clicked");
	}

	public void onion() throws InterruptedException {

		Thread.sleep(2000);

		driver.findElement(By.linkText("Onion")).click();

		System.out.println("Onion clicked");
	}

	public void again_click_on_agriculture() throws InterruptedException {

		Thread.sleep(2000);

		driver.findElement(By.linkText("Products")).click();

		Thread.sleep(1000);

		driver.findElement(By.linkText("Agriculture & Processed Foods")).click();

		System.out.println("Agriculture clicked again");
	}

	public void makhana() throws InterruptedException {

		Thread.sleep(2000);

		driver.findElement(By.linkText("Makhana")).click();

		System.out.println("Makhana clicked");
	}

	public void spices() throws InterruptedException {

		Thread.sleep(2000);

		driver.findElement(By.linkText("Products")).click();

		Thread.sleep(1000);

		driver.findElement(By.linkText("Spices")).click();

		System.out.println("Spices clicked");
	}

	public void navigate() throws InterruptedException {

		Thread.sleep(3000);

		driver.navigate().back();

		System.out.println("Navigated Back");
	}
	public void close() {
		driver.close();
		System.out.println("Driver closed");

	}
}
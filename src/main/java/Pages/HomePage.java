package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class HomePage {

	ChromeDriver driver;
	public  HomePage(ChromeDriver driver) {
	    this.driver = driver;
	}
	
	
	public void homepage() {
		System.out.println("user is on homepage");	
	}
	
		
	public void print_title_of_home_page() {
	    System.out.println("Title="+driver.getTitle());
	}

	
	public void get_another_title_of_home_page() throws InterruptedException {
	  Thread.sleep(3000);
	  String text1= driver.findElement(By.xpath("//*[@id=\"about\"]/div/div/div[1]/h1")).getText();
	  System.out.println("Title:"+text1);
	  
	  String info=driver.findElement(By.xpath("/html/body/div/div/main/section[2]/div/div/div[2]")).getText();
	  System.out.println("Info:"+info);
	}

	
	public void driver_close() throws InterruptedException {
		Thread.sleep(5000);
	    driver.close();
	    System.out.println("driver closed");
	}

}
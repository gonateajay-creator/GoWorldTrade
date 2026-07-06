package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class AboutPage {
	ChromeDriver driver;

	public AboutPage(ChromeDriver driver) {
		this.driver=driver;
	}
	
	

	public void about_page() {
	   System.out.println("user is on about page"); 
	}

	
	public void click_on_about() {
		driver.findElement(By.linkText("About")).click();
	}

	
	public void title() throws InterruptedException {
		Thread.sleep(1000);
		 String text = driver.findElement(By.xpath("//h2[contains(text(),'About Our Company')]") ).getText();
		 System.out.println("About Company Text: " + text);
			   
		 String content=driver.findElement(By.xpath("/html/body/div/div/div/section/div/div[1]/div[2]/p[1]")).getText();
		 System.out.println("Info:"+content);
	}

	
	public void print_1st_card() throws InterruptedException {
		Thread.sleep(1000);
			String text1 = driver.findElement(By.xpath("//h4[contains(text(),'Our Mission')]")).getText();
		    
		    System.out.println("First Card: " + text1);
		    
		    String content1=driver.findElement(By.xpath("//p[contains(text(),'To enable seamless international trade by offering high-quality, ethically sourced goods and building lasting relationships.')]")).getText();
		    System.out.println(("Content:" +content1));
	}

	
	public void print_2nd_card() throws InterruptedException {
				Thread.sleep(1000);
		 		String text2 = driver.findElement(By.xpath("/html/body/div/div/div/section/div/div[2]/div[2]/div/h4")).getText();
			    System.out.println("Second Card: " + text2);
			    
			    
			    String content2=driver.findElement(By.xpath("/html/body/div/div/div/section/div/div[2]/div[2]/div/p")).getText();
			    System.out.println(("Content:" +content2));
			    
	}

	
	public void print_3rd_card() throws InterruptedException {
			Thread.sleep(1000);
			String text3 = driver.findElement(By.xpath("/html/body/div/div/div/section/div/div[2]/div[3]/div/h4")).getText();
		    System.out.println("Third Card: " + text3);
		    
		    String content3=driver.findElement(By.xpath("/html/body/div/div/div/section/div/div[2]/div[3]/div/ul")).getText();
		    System.out.println(("Content:" +content3));
	}

	
	public void info_display() {
	   System.out.println("info display successfully");
	   driver.close();
	}

	
	
}
package Pages;



import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;
import utility.BrowserDriver;

public class HomePage extends BrowserDriver {
	
	
	public static String hamburger_menu_icon="//*[@id=\"menuToggle\"]/input";
	
	public static String sign_in_portal="//*[@id=\"menu\"]/a[2]/li";
	
	public static String online_product_xpath="//*[@id=\"menu\"]/a[3]/li";
	
	 
	
	
	public static void click_hamburger_icon() throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
	  
		driver= new ChromeDriver();
		
		driver.manage().window().maximize();
	  
	    driver.get("https://anupdamoda.github.io/AceOnlineShoePortal/index.html");
	    
	    Thread.sleep(1000);
	    
	    driver.findElement(By.xpath(hamburger_menu_icon)).click();	
	    Thread.sleep(1000);
	}
	
	public static void SignIn_Portal() throws InterruptedException {
		
		
		driver.findElement(By.xpath(sign_in_portal)).click();
	}
	
	public static void click_OnlinePorduct() throws InterruptedException {
		
		
		driver.findElement(By.xpath(online_product_xpath)).click();
		Thread.sleep(1000);
	}
	
	
	

}

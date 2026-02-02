package Pages;

import static org.junit.Assert.assertEquals;

import org.openqa.selenium.By;



import utility.BrowserDriver;

public class LoginPage extends BrowserDriver {
	
	  static String username_txt_id="usr";
	
	   static String password_txt_id="pwd";
	
	   static String login_button="//*[@id=\"second_form\"]/input";
	   
	   
	  static String RegistorButton_ID="NewRegistration";
	   
	static String productcategory_Formalshoes="//*[text( )='Formal Shoes']";
		
	static String productcategory_Sports="//*[text( )='Sports']";
	static String productcategory_Sneakers="//*[text( )=\"Sneakers\"]";
	
	
	public static void username_sendkey(String username) throws InterruptedException {
		driver.findElement(By.id(username_txt_id)).sendKeys(username);
		Thread.sleep(1000);
	}
	
	public static void passcode_sendkey(String password) throws InterruptedException {
			driver.findElement(By.id(password_txt_id)).sendKeys(password);
			Thread.sleep(1000);
		
	}
		
	public static void click_login() throws InterruptedException {
		driver.findElement(By.xpath(login_button)).click();
		Thread.sleep(1000);
		
	}
	
	public static void visualText_productcategory_FormalShoes() {
		String actualporductcateogry_fs=driver.findElement(By.xpath(productcategory_Formalshoes)).getText();
		assertEquals("Formal Shoes" , actualporductcateogry_fs);
		
	}
	public static void visualText_productcategory_Sports() {
		String actualporductcateogry_ss=driver.findElement(By.xpath(productcategory_Sports)).getText();
		assertEquals("Sports",actualporductcateogry_ss);
	}
	public static void visualText_productcategory_Sneakers() {
		String actualporductcateogry_sn=driver.findElement(By.xpath(productcategory_Sneakers)).getText();
		assertEquals("Sneakers", actualporductcateogry_sn);
	}
	
	public static void Registorbutton_click() throws InterruptedException {
		driver.findElement(By.id(RegistorButton_ID)).click();
		Thread.sleep(1000);
	}
	
}

package Pages;

import static org.junit.Assert.assertEquals;

import org.openqa.selenium.By;

import utility.BrowserDriver;

public class RegistrationPage extends BrowserDriver{
	
	static String registrationpage_xpath="/html/body/center/h1";
	
	
	public static void registationpage() {
		
		String actualpageheader=driver.findElement(By.xpath(registrationpage_xpath)).getText();
		
		assertEquals("User Registration Page",actualpageheader);
		
	}
	
	

}

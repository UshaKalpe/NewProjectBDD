package Pages;



import static org.junit.Assert.assertEquals;

import org.openqa.selenium.By;

import utility.BrowserDriver;

public class OnlineProductpage extends BrowserDriver{
	
		
	public static String formalshoe_drodown_xpath="//*[contains(@class,'formalshoedropdown')]";
	
	public static String formalshoe_webtable="/html/body/div[2]/table";
	
	public static String formalshoe_webtable_tr="/html/body/div[2]/table/tbody/tr[1]/td[1]";
	
public static void click_formalshoedordown() throws InterruptedException {
	driver.findElement(By.xpath(formalshoe_drodown_xpath)).click();
	Thread.sleep(1000);
}

public static void getText_formalshoes_firstrowvalue() throws InterruptedException{
	
	driver.findElement(By.xpath(formalshoe_webtable_tr)).getText();
	
}


public static void actual_formalshoes_firstrowvalue() {
	
	String actual_fristrowvalue=driver.findElement(By.xpath(formalshoe_webtable_tr)).getText();
	System.out.println(actual_fristrowvalue);
	assertEquals("   Classic Cheltenham",actual_fristrowvalue);
	
}


}

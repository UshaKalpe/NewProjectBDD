package stepDefinition;

import io.cucumber.java.en.Given;
import utility.BrowserDriver;

import static Pages.HomePage.*;


public class Home extends BrowserDriver{
	
    @Given("User navigate to Login page")
        public static void User_navigate_to_Login_page() throws InterruptedException {
    	click_hamburger_icon();
    	SignIn_Portal();
    	
    }
    
    @Given("User navigate to online products page")
	public void user_navigate_to_online_products_page() throws InterruptedException {
    	click_hamburger_icon();
    	click_OnlinePorduct();
	    
	}

}

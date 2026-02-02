package stepDefinition;

import static Pages.LoginPage.*;

import Pages.LoginPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utility.BrowserDriver;

public class login extends BrowserDriver {

	 
	 @When("User enter {string} and {string}")
	 public void User_enter_username_and_password(String username, String password) throws InterruptedException {
		   
		   LoginPage.username_sendkey(username);
		   LoginPage.passcode_sendkey(password);
		   click_login();  	

	}
	   


		@Then("^User should be able to view the prodcut category$")
	    public void User_should_be_able_to_view_the_prodcut_category() {
			
			visualText_productcategory_FormalShoes();
			visualText_productcategory_Sports();
			visualText_productcategory_Sneakers();
			 
		 }
		
	    @When("^User clicks on new Registration button$")
	    public void User_clicks_on_new_Registration_button() throws InterruptedException {
	    	Registorbutton_click();
	    	
	    }
		

}

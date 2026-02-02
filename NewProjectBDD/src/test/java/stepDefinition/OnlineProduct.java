package stepDefinition;

import utility.BrowserDriver;
import static Pages.OnlineProductpage.*;


import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class OnlineProduct extends BrowserDriver{
	
	
	@When("User clicks on formal shoes dropdown")
	public void user_clicks_on_formal_shoes_dropdown() throws InterruptedException {
		
		
		click_formalshoedordown();
		
		
	    
	}
	@Then("User should be able to view the prodcut")
	public void user_should_be_able_to_view_the_prodcut() throws InterruptedException{
	    
		getText_formalshoes_firstrowvalue();
		
		actual_formalshoes_firstrowvalue();
		
		
	}
	
	


}

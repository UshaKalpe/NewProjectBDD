package stepDefinition;

import io.cucumber.java.en.Then;
import utility.BrowserDriver;


import static Pages.RegistrationPage.*;


public class NewUserRegiration extends BrowserDriver {
	
	@Then("User should be able to view the Registration page")
	public void user_should_be_able_to_view_the_registration_page() {
		registationpage();
	}

}

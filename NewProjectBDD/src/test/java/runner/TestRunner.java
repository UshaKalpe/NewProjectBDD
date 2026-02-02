package runner;





import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

// @RunWith(Cucumber.class)
@CucumberOptions(
		
		tags="@Smoke",
		features="src/test/java/features",
		glue= {"utility","stepDefinition"},
		plugin= {"pretty","io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm","html:target/htmltarget.html"}
		)

public class TestRunner extends AbstractTestNGCucumberTests{

}

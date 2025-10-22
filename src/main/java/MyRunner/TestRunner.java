package MyRunner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features = "C:/Users/Reddybabu/eclipse-workspace/FreeCRMCucumberBDDFramework/src/main/java/Features/login.feature", glue = {
		"stepDefinition" },
//tags= "@All",
//plugin = {"pretty", "html:target/cucumber-reports.html"},
		plugin = { "pretty", "json:target/MyReports/reports.json", "junit:target/MyReports/reports.xml" },

		monochrome = false, // display the console output in a proper readable format
		dryRun = false // to check the mapping is proper between feature file and step def file
//tags = "~@SmokeTest"
)

public class TestRunner {

}

//ORed : tags = {"@SmokeTest , @RegressionTest"} -- execute all tests tagged as @SmokeTest OR @RegressionTest
//ANDed : tags = tags = {"@SmokeTest" , "@RegressionTest"} -- execute all tests tagged as @SmokeTest AND @RegressionTes
//tags = {"~@SmokeTest" , "~@RegressionTest", "~@End2End"}

//tags = "@SmokeTest or @RegressionTest" // OR condition
//tags = "@SmokeTest and @RegressionTest" // AND condition
//tags= "not @End2End and @SmokeTest",
//tags= "@All",
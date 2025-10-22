
package stepDefinition;
//
import java.util.Map;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

/*Hooks is not part of Feature file but background it is a part of feature file, we inititiate in the step definition file in the form of @Before and @After
it means it is set up and teardown*/

public class HooksStepDefinition {
	WebDriver driver;

	@Then("^user is on deal page$")
	public void user_is_on_deal_page() {
		driver.switchTo().frame("mainpanel");
		Actions ac = new Actions(driver);
		ac.moveToElement(driver.findElement(By.xpath("//a[contains(text(),'Deals')]"))).build().perform();
		driver.findElement(By.xpath("//a[contains (text(),'New Deal')]")).click();

	}

	@Then("^user fills the deals form \"(.*)\" and \"(.*)\" and \"(.*)\" and \"(.*)\"$")
	public void user_fills_deals_form(DataTable dealsdata) {
		for (Map<String, String> dealspage : dealsdata.asMaps(String.class, String.class)) {
			driver.findElement(By.id("title")).sendKeys(dealspage.get("Title"));
			driver.findElement(By.id("amount")).sendKeys(dealspage.get("Amount"));
			driver.findElement(By.id("probability")).sendKeys(dealspage.get("Probability"));
			driver.findElement(By.id("commission")).sendKeys(dealspage.get("Commission"));
		}
	}
	public void user_fills_deals_form(String Title, String Amount, String Probability, String Commission) {
		driver.findElement(By.id("title")).sendKeys(Title);
		driver.findElement(By.id("amount")).sendKeys(Amount);
		driver.findElement(By.id("probability")).sendKeys(Probability);
		driver.findElement(By.id("commission")).sendKeys(Commission);

	}

	@Then("^deal is created$")
	public void deal_is_created() {
		driver.findElement(By.xpath("//input[@type='submit' and @value='Save']")).click();

	}

}

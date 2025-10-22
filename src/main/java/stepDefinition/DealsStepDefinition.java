package stepDefinition;

import java.util.List;
import java.util.Map;

import java.util.concurrent.TimeUnit;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class DealsStepDefinition {

	WebDriver driver;

	@Given("^User is present on Login Page$")

	public void User_present_on_Login_Page() {
		System.setProperty("webdriver.chrome.driver",
				"C:/Users/Reddybabu/OneDrive/Documents/SeleniumDrivers/chromedriver.exe");
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--remote-allow-origins=*");
		driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.get("https://classic.freecrm.com/index.html");
	}

	@When("^Title of the Login Page is FREE CRM$")

	public void Title_of_the_login_page_is_Free_CRM() {
		String title = driver.getTitle();
		System.out.println(title);
		Assert.assertEquals("Free CRM software for customer relationship management, sales, and support.", title);
	}

	@Then("^User enters the \"(.*)\" and \"(.*)\"$")
	public void user_enters_username_password(String username, String password) {
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys(username);
     	driver.findElement(By.xpath("//input[@name='password']")).sendKeys(password);
	}

	@Then("^User clicks on Login button$")
	public void user_click_on_login_button() {
		driver.findElement(By.xpath("//input[@value='Login']")).click();
	}

	@Then("^User is on Homepage$")
	public void user_on_homepage() {
		String homepagetitle = driver.getTitle();
		System.out.println("Home Page title ::" + homepagetitle);
		Assert.assertEquals("CRMPRO", homepagetitle);
	}

	@Then("^User moves to new deals page$")
	public void user_moves_to_contacts_link() {
		driver.switchTo().frame("mainpanel");
		Actions ac = new Actions(driver);
		ac.moveToElement(driver.findElement(By.xpath("//a[contains(text(),'Deals')]"))).build().perform();
		driver.findElement(By.xpath("//a[contains (text(),'New Deal')]")).click();
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

	}

	@Then("^User enters deals details$")
	public void user_enters_deals_details(DataTable dealdata) {
		 //List<List<String>> dealspage = dealdata.asLists();
		//for(List<String> e : dealspage) {
		for (Map<String, String> dealspage : dealdata.asMaps(String.class, String.class)) {
			driver.findElement(By.id("title")).sendKeys(dealspage.get("title"));
			driver.findElement(By.id("amount")).sendKeys(dealspage.get("amount"));
			driver.findElement(By.id("probability")).sendKeys(dealspage.get("probability"));
			driver.findElement(By.id("commission")).sendKeys(dealspage.get("commission"));

			driver.findElement(By.xpath("//input[@type='submit' and @value='Save']")).click(); // save button

			Actions ac = new Actions(driver);
			ac.moveToElement(driver.findElement(By.xpath("//a[contains(text(),'Contacts')]"))).build().perform();
			driver.findElement(By.xpath("//a[contains (text(),'New Contact')]")).click();
		}
	}

	@Then("^Close the browser$")
	public void close_the_browser() {
		driver.quit();
	}
}

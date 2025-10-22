package stepDefinition;

import java.util.concurrent.TimeUnit;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginStepDefinition {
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

	// Reg Exp:
	// 1. \"([^\"]*)\"
	// 2. \"(.*)\"

	@Then("^User enters the \"(.*)\" and \"(.*)\"$")
	public void user_enters(String username, String password) {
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

	@Then("^User moves to contacts link$")
	public void user_moves_to_contacts_link() {
		driver.switchTo().frame("mainpanel");
		Actions ac = new Actions(driver);
		ac.moveToElement(driver.findElement(By.xpath("//a[contains(text(),'Contacts')]"))).build().perform();
		driver.findElement(By.xpath("//a[contains (text(),'New Contact')]")).click();
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

	}

	@Then("^User enters contact details \"(.*)\" and \"(.*)\" and \"(.*)\"$")
	public void user_enters_contacts_details(String firstname, String lastname, String position) {
		driver.findElement(By.id("first_name")).sendKeys(firstname);
		driver.findElement(By.id("surname")).sendKeys(lastname);
		driver.findElement(By.id("company_position")).sendKeys(position);
		driver.findElement(By.xpath("//input[@type='submit' and @value='Save']")).click();

	}

	@Then("^Close the browser$")
	public void close_the_browser() {
		driver.quit();
	}
}

// 	package MyHooks;
//
//import java.util.concurrent.TimeUnit;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;
//
//import io.cucumber.java.After;
//import io.cucumber.java.Before;
//import io.cucumber.java.en.Given;
//
//public class FreeCRMHooks {
//	
//	public  WebDriver driver;
//	
//	@Before
//	public void setUP() {
//
//		System.setProperty("webdriver.chrome.driver",
//				"C:/Users/Reddybabu/OneDrive/Documents/SeleniumDrivers/chromedriver.exe");
//	ChromeOptions options = new ChromeOptions();
//		options.addArguments("--remote-allow-origins=*");
//	driver = new ChromeDriver(options);
//	driver.manage().window().maximize();
//		driver.get("https://classic.freecrm.com/index.html");
//		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
//	}
//
//	@After
//	public void teardown() {
//		driver.quit();
//	}
//}
//
////	@Given("^user enters \"(.*)\" and \"(.*)\"$")
////	public void user_enters_un_and_pswd_and_login(String username, String password) {
////		driver.findElement(By.xpath("//input[@name='username']")).sendKeys(username);
////	driver.findElement(By.xpath("//input[@name='password']")).sendKeys(password);
////		driver.findElement(By.xpath("//input[@value='Login']")).click();	}
////
////}
//

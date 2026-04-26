package stepDefinition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginScenarioStepDef {

	public WebDriver driver;
	@Given("initialize the driver")
	public void initialize_the_driver() {
	    driver = new ChromeDriver();
	}

	@When("navigate to url")
	public void navigate_to_url() {
	    driver.get("https://login.salesforce.com/?locale=in");
	}

	@When("user enter id and password")
	public void user_enter_id_and_password() {
	    driver.findElement(By.xpath("//input[@id = 'username']")).sendKeys("test@gmail.com");
	    driver.findElement(By.xpath("//input[@id = 'password']")).sendKeys("test@123");
	    driver.findElement(By.xpath("//input[@id = 'Login']")).click();
	}

	@Then("user should be able to login successfully")
	public void user_should_be_able_to_login_successfully() {
	    System.out.println("Login is successful");
	}

}

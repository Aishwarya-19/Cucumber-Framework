package stepDefinition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginScenarioStepDefOutline {

	public WebDriver driver;
	@Given("initialize the browser with chrome")
	public void initialize_the_browser_with_chrome() {
	    driver = new ChromeDriver();
	}

	@Given("Navigate to URL {string}")
	public void navigate_to_url(String url) {
	    driver.get(url);
	}

	@When("^user enters (.+) and (.+) and clicks on login button$")
	public void user_enters_username_and_password_and_clicks_on_login_button(String username, String password) {
		driver.findElement(By.xpath("//input[@id = 'username']")).sendKeys(username);
	    driver.findElement(By.xpath("//input[@id = 'password']")).sendKeys(password);
	    driver.findElement(By.xpath("//input[@id = 'Login']")).click();
	}

	@Then("user should be logged in successfuly")
	public void user_should_be_logged_in_successfuly() {
	    System.out.println("User login successfully");
	}

}

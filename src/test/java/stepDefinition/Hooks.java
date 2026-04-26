package stepDefinition;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
	
	@Before(order=1) //order of execution = 2
	public void beforescenario() {
		System.out.println("Start the browser and clear the cookies");
	}
	@Before(order=0) //order of execution = 1
	public void beforescenariostart() {
		System.out.println("----------Start of scenario----------");
	}
	@After(order = 0) //order of execution = 4
	public void afterscenariofinish() {
		System.out.println("----------End of scenario----------");
	}
	@After(order = 1) //order of execution = 3
	public void afterscenario() {
		System.out.println("Log out the user and close the browser");
	}
}

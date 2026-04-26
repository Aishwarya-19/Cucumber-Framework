package cucumberOptions;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		//path of feature file
		features = {"C:\\Users\\Aishwarya\\eclipse-workspace\\Cucumber-Framework\\src\\test\\java\\feature\\loginScenario.feature"},
		glue = {"stepDefinition", "hooks"} //package name
		)

public class TestRunner {

}

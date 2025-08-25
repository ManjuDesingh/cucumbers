package runner;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
	features="src\\test\\resources\\Features\\Login.feature",
	glue="stepdefinitions",
	plugin= {"pretty","html:reports/Cucumber-html-report.html"}
	
	)
public class TestRunner extends AbstractTestNGCucumberTests {

}

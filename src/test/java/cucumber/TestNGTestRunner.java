package cucumber;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
// cucumber -> Using TestNG, JUnit to running tests with TestRunner
@CucumberOptions( features="src/test/java/cucumber", glue="pnbacademy.stepDefinitions", monochrome=true, tags="@Regression", plugin= {"html:target/cucumber.html"})
public class TestNGTestRunner extends AbstractTestNGCucumberTests {

}

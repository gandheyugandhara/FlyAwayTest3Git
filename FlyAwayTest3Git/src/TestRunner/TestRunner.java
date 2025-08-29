package TestRunner;
import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "D:\\Yugandhara\\Capstone\\FlyAway2\\FlyAwayTest2\\src\\feature",   // path to your .feature files
    glue = "stepdefinationsfa",                   // package where your step defs live
    plugin = {
        "pretty",
        "html:target/cucumber-reports.html",
        "json:target/cucumber.json"
    },
    monochrome = true
)

public class TestRunner {

}

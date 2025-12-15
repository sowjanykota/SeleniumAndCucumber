import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(plugin = {"pretty", "html:target/cucmber-reports",
        "rerun:target/failedscenario.txt"},
        features = "@target/failedscenario.txt",
        glue = {"steps"})

public class TestRunnerReRunner {
}

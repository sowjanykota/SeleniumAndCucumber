import io.cucumber.core.options.CucumberOptionsAnnotationParser;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        plugin = {"pretty", "html:target/cucmber-reports",
        "rerun:target/failedscenario.txt"},
        features = "src/test/resources/features",
        glue = {"steps"},
        tags = "@Smoke and @Regression"

)
public class TestRunner{
}

package Runner;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.SelectFile;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;
import static io.cucumber.junit.platform.engine.Constants.PLUGIN_PROPERTY_NAME;
import static io.cucumber.junit.platform.engine.Constants.FILTER_TAGS_PROPERTY_NAME;

@Suite
@SelectFile("src/test/resources/Feature/GStempFeature.feature")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "GSconfig")
@ConfigurationParameter(key = FILTER_TAGS_PROPERTY_NAME, value = "@run")
@ConfigurationParameter(
        key = PLUGIN_PROPERTY_NAME,
        value = "pretty, html:target/CucumberReport.html, json:target/Cucumber.json, junit:target/Cucumber.xml"
)
public class TestRunner {

}
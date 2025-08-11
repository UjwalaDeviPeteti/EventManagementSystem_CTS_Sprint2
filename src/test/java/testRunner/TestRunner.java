package testRunner;

import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.AbstractTestNGCucumberTests; 

//import io.cucumber.junit.CucumberOptions;

//@RunWith(Cucumber.class)
@CucumberOptions(
					//features= {"src/test/resources/Features/BookingDDT.feature","src/test/resources/Features/ContactUsDDT.feature"},
		            features= {"src/test/resources/Features/"},
					glue={"stepDefinitions"},
					tags="@t0001 or @t0002 or @t0003 or @t0004 or @t0005 or @t0006",
					plugin={"pretty","html:reports/myreport.html", 
							  "rerun:target/rerun.txt",
//							  "html:target/cucumber-html-report.html",
//						        "json:target/cucumber.json",
//						        "testng:target/cucumber-testng.xml",
							  "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
							},
							
					dryRun=false,    // checks mapping between scenario steps and step definition methods
					monochrome=true,    // to avoid junk characters in output
					publish=true   // to publish report in cucumber server
					//tags="@t0001 or @t0002 or @t0003 or @t0004 or @t0005 or @t0006"
		)
public class TestRunner extends AbstractTestNGCucumberTests {

		}

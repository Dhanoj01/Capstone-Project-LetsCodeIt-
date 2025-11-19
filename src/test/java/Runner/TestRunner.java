package Runner;
import org.junit.AfterClass;
import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import utility.ExtentReportManager;




@RunWith(Cucumber.class)

@CucumberOptions(
		features = "src/test/java/Features" ,
		glue = {"StepDefination"},
		
				monochrome = true,                     
		        dryRun = false,   
		  //      plugin = {"com.avenstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
		        
		plugin = {"pretty","html:target/Html_fINAL_ReportsS/"
				
		}
		)

public class TestRunner {

	@AfterClass
    public static void tearDown() {
        ExtentReportManager.getInstance().flush();
    }
	
}


package vinayakshastri;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;

import org.testng.annotations.Test;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class AppiumBasics {

	
		@Test
		
		public void AppiumTest() throws MalformedURLException, URISyntaxException   // Method | all code executed from here | No need of public statci void main
		{
		
			// Starting sever
//			AppiumServiceBuilder service = new AppiumServiceBuilder();
//			service.usingDriverExecutable("C:\\Users\\COMP\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib\\main.js").withIPAddress("127.0.0.1").
			//service.start();
			
			// Statring device and App
			UiAutomator2Options options = new UiAutomator2Options();
			options.setApp("C:\\Users\\COMP\\eclipse-workspace\\Appium\\src\\test\\java\\resources\\ApiDemos-debug.apk");
			options.setDeviceName("Android_13");
			
		// Need to create OBJECT of (AndroidDriver, IOSdriver)driver class	
			 // Appium Code => Appium Server -> Mobile
			AndroidDriver driver = new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(), options) ;
			
			
			// Code
	}

}

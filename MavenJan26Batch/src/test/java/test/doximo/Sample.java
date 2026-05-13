package test.doximo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Sample {	
	public static WebDriver driver;
	@Parameters({"browser"})
	@Test
	private void tc1(String brw) {
		if(brw.equals("chrome")){
			driver=new ChromeDriver();
			driver.manage().window().maximize();
		}else if(brw.equals("edge")) {
			System.setProperty("webdriver.edge.driver", "C:\\drivers\\msedgedriver.exe");
			EdgeOptions options = new EdgeOptions();
			options.addArguments("--remote-allow-origins=*");
			driver=new EdgeDriver(options);
			driver.manage().window().maximize();
		}
		driver.get("https://www.demoblaze.com/");
	}
	

	
}

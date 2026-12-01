package com.baseclass;

import java.awt.AWTException;
import java.awt.Robot;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {
	public static WebDriver driver;
	public static Actions a;
	public static Robot r;
	public static Alert A;
	public static JavascriptExecutor js;
	public static TakesScreenshot tk;

	
	

	public static WebDriver launchBroswer(String browser) {

		if (browser.equalsIgnoreCase("Chrome")) {
			
			WebDriverManager.chromedriver().setup();

//			ChromeOptions options = new ChromeOptions();
//			options.addArguments("--disable-notifications");
//			driver = new ChromeDriver(options);
		
	       
			ChromeOptions options = new ChromeOptions();

			options.addArguments("--incognito");
	        options.addArguments("--disable-blink-features=AutomationControlled");
	        options.addArguments("--disable-infobars");
	        options.addArguments("--disable-notifications");
	        options.addArguments("disable-popup-blocking");

	 
	        driver = new ChromeDriver(options);
			


			
			
			
			
		}

		else if (browser.equalsIgnoreCase("edge")) {
			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();

		}

		else if (browser.equalsIgnoreCase("Chrome Browser")) {
			 ChromeOptions options = new ChromeOptions();
		        
		        // Password save & autofill popup disable
		        options.addArguments("--disable-save-password-bubble");
		        options.addArguments("--disable-notifications");
		        options.addArguments("--disable-popup-blocking");
		        
		        // Chrome Profile-level password manager disable
		        options.addArguments("disable-password-generation");
		        options.addArguments("disable-autofill-keyboard-accessory-view");
		        options.addArguments("disable-features=PasswordManagerEnabled");

		        // ChromeDriver உருவாக்கு
		        driver = new ChromeDriver(options);
		        
		        // URL open செய்
		        driver.get("https://sftp.mcxindia.com/Web%20Client/ListDir.htm");
		}

		driver.manage().window().maximize();

		return driver;
	}

	
	
	public static void getScreenshot(String name) throws IOException {
		
		File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        FileHandler.copy(src, new File("D:\\Project\\RMS\\Images\\" + name + ".png"));
        System.out.println("Screenshot saved as: " + name + ".png");

	}

	
}

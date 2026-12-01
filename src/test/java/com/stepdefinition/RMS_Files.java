package com.stepdefinition;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.baseclass.BaseClass;

import atu.testrecorder.ATUTestRecorder;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class RMS_Files extends BaseClass {
	
	public static ATUTestRecorder recorder;

	@Before
	public static void beforeStartTestCase() throws Exception {
		
		DateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy HH-mm-ss");
		Date date = new Date();
		recorder = new ATUTestRecorder("C:\\Users\\Kanniappan\\git\\repository3\\RMS\\Video", "RecordedVideo-" + dateFormat.format(date), false);
		recorder.start();

	}
	
	 

	@After
	public static void afterTestCase() throws Exception {

		recorder.stop();

		//driver.manage().deleteAllCookies();

	}

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}

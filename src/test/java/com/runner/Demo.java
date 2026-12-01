package com.runner;

import java.text.SimpleDateFormat;
import java.util.Calendar;

public class Demo {

	public static void main(String[] args) {
		
		
		SimpleDateFormat sdf = new SimpleDateFormat("M/d/yyyy");

        // Create calendar instance
        Calendar cal = Calendar.getInstance();

        // Today’s date
        String expectedDate = sdf.format(cal.getTime());
        System.out.println(expectedDate);
		
//		
//		//String s = "Margin Detail Report 20251103 (1).csv";
//		//String s = "Bhavcopy_MCX_CO_0_0_0_20251031_F_0000 (1).csv";
//		String s = "MCXRPF-20251031-0711-01-I.spn";
//
//        // Regex to remove space + (number) before .csv
//        //String updated = s.replaceAll("\\s*\\(\\d+\\)(?=\\.csv)", "");
//        String updated = s.replaceAll("\\s*\\(\\d+\\)(?=\\.spn)", "");
//
//        System.out.println("Original: " + s);
//        System.out.println("Updated : " + updated);
		
		
//		 SimpleDateFormat sdf = new SimpleDateFormat("M/d/yyyy");
//
//	        // Create calendar instance
//	        Calendar cal = Calendar.getInstance();
//
//	        // Today’s date
//	        String today = sdf.format(cal.getTime());
//	        System.out.println("Today Date: " + today);
//
//	        // Yesterday’s date
//	        cal.add(Calendar.DATE, -1);
//	        String yesterday = sdf.format(cal.getTime());
//	        System.out.println("Yesterday Date: " + yesterday);
//
//	        // Day before yesterday
//	        cal.add(Calendar.DATE, -1);
//	        String beforeYesterday = sdf.format(cal.getTime());
//	        System.out.println("Day Before Yesterday: " + beforeYesterday);
		
		
		
		
		
		
		
		
	}
	
}

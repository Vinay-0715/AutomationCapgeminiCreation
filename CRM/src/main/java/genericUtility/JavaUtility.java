package genericUtility;

import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Random;

public class JavaUtility {
	public int generateRandomNumber() {
		Random ran= new Random();
		int r = ran.nextInt(3000);
		return r;
	}
	
	public String generateSystemDateYYYYMMDD() {
		java.util.Date d= new java.util.Date();
		SimpleDateFormat simple= new SimpleDateFormat("yyyy-MM-dd");
		String currentDate = simple.format(d);
		return currentDate;
	}
	
	public String generateRequiredDateYYYMMDD(int days) {
		java.util.Date d= new java.util.Date();
		SimpleDateFormat simple= new SimpleDateFormat("yyyy-MM-dd");
		simple.format(d);
		Calendar cal = simple.getCalendar();
		cal.add(Calendar.DAY_OF_MONTH, days);
		String reqDate = simple.format(cal.getTime());
		return reqDate;
}
	
}


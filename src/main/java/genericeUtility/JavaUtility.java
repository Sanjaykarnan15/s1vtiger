package genericeUtility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtility {
	/**
	 * This method is used top get calendar details.
	 * @param string 
	 * @return
	 */
		public String getCalendardetails(String pattern) {
			Calendar cal=Calendar.getInstance();
			Date date = cal.getTime();
			SimpleDateFormat sdf = new SimpleDateFormat(pattern);
			String value = sdf.format(date);
			return value;
		}
		public int getRandomnumber(int bound) {
			Random r = new Random();
			int n = r.nextInt(bound);
			return n;
		}

}

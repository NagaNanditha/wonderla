package generic_Utility;


import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class JavaFileUtility {
	
	
	public String getSystemDateAndTime() {
		Date d=new Date();
		String currentDateAndTime=d.toString().replace(" ", "_").replace(":", "_");
		return currentDateAndTime;
	}
	
	//getting date after adding some days
	public String generateRequiredDateddmmYYYY(int daystoadd) {
		LocalDate date=LocalDate.now().plusDays(daystoadd);
		DateTimeFormatter formater=DateTimeFormatter.ofPattern("dd-mm,YYYY");
		String requiredDate=date.format(formater);
		return requiredDate;
	}
	
	//get system date
	public String generateSystemDateddmmYYYY() {
		Date date=new Date();
		SimpleDateFormat simple_date=new SimpleDateFormat("dd-mm,YYYY");
		String currentdate=simple_date.format(date);
		return currentdate;
		
	}

}

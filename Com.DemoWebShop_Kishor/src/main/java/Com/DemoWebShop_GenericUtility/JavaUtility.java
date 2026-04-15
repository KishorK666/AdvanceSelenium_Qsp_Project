package Com.DemoWebShop_GenericUtility;

import java.time.LocalDate;

public class JavaUtility {
  public String localDateAndTime() {
String date =  LocalDate.now().toString().replaceAll(":", "")	.replaceFirst("-", "") .replaceFirst(".", "") ;
 return date;
  }
}

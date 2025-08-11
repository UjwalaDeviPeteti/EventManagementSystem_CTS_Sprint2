package utilities;

import java.util.HashMap;
import java.util.List;

public class BookingData {
    public static List<HashMap<String, String>> excelData = BookingReader.data("src/test/resources/testData/Updated_EventBookings.xlsx", "Sheet1");
}

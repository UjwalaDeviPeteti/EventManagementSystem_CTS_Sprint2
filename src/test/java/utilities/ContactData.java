package utilities;

import java.util.HashMap;
import java.util.List;

public class ContactData {
    public static List<HashMap<String, String>> excelData = BookingReader.data("src/test/resources/testData/ContactUsForm.xlsx", "Sheet1");
}

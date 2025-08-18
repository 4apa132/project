package project.parser;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DateTimeParser {
    static DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    public static String getDateTimeToString(LocalDateTime dateTime){
        return  dateTime.format(formatter);
    }
    public static LocalDateTime getStringToDateTime(String string){
        return LocalDateTime.parse(string,formatter);
    }
}

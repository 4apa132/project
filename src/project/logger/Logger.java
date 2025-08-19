package project.logger;

import project.bin.User;
import project.parser.DateTimeParser;

import java.time.LocalDateTime;

public class Logger {
    public Logger() {
    }

    public static void logger(User user, String operation){
        Writer writer = new Writer("files/"+user.getId()+"log.txt");
        String datetime = DateTimeParser.getDateTimeToString(LocalDateTime.now());
        String userLogin = user.getLogin();
        String log = datetime + " || " + userLogin + " || " + operation;
        writer.write(log);


    }

}

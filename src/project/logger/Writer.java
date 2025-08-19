package project.logger;


import project.bin.User;
import project.parser.DateTimeParser;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class Writer {
    private String path;

    public Writer(String path) {
        this.path = path;
    }

    public void write(String log) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(path,true))) {
                bw.write(log);
                bw.newLine();
                bw.flush();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}

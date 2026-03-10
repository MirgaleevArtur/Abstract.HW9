package logger;

import java.time.LocalDateTime;

public class SmartLogger implements Logger {
    private int count = 0;

    @Override
    public void log(String msg) {
        count++;
        String result = msg.toLowerCase().contains("error") ? "ERROR" : "INFO";

        System.out.println(result + "#" + count + " [" + LocalDateTime.now() + "] " + msg);
    }
}
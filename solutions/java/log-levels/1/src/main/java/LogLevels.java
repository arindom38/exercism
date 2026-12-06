public class LogLevels {
    
    public static String message(String logLine) {
        return logLine.split(":")[1].trim();
    }

    public static String logLevel(String logLine) {
       String logs = logLine.split(":")[0];
       return logs.substring(logs.indexOf('[')+1,logs.indexOf(']')).toLowerCase();
    }

    public static String reformat(String logLine) {
        return String.format("%s (%s)",message(logLine),logLevel(logLine));
    }
}

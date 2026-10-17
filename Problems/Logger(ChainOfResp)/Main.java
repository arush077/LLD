package Problems.Logger;


class LoggerService{





    void logMessage(Log log){
        System.out.println("Logging message: " + log.messageString + " with level: " + log.level + " in format: " + log.format + " to output: " + log.output);
    }
}


class Log{
    String messageString;
    int timeStamp;
    LogLevel level;
    Format format;
    Output output;
}

enum LogLevel{
    ERROR,
    WARN,
    INFO
}

enum Format{
    PLAIN_TEXT, 
    JSON
}

enum Output{
    FILE, 
    TERMINAL, 
    DB
}




public class Main {
    
}

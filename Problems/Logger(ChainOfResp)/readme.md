Supports different Log Levels = (EWI) = error warn info = this should be extensible to add more in future 
Output = console or file or DB 
Format = PlainText or JSON

Concurrency 
When multiple threads log at the same time, how to handle that
Issue thread1="Arush" thread2 = "Shetty" we dont want it to become = "ArShuetyt"



Entities = 

Logger (singleton)

1. LogLevel (enum) = error, warn, info
2. LogMessage = LogLevel + Message + Timestamp

3. For the formats, use strategy design pattern 
    LogFormatter <interface>
    PlainTextFormat + JSONFormat





https://www.youtube.com/watch?v=hOzH7ecc8vg

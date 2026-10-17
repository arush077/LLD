1. Every file has first line as package Problems.Test.folderName
2. U need to import the entire folders like in Main you need to import : import Problems.Test.strategies.*
3. Compile ka command me slight change, because sab subfolders ke andar jaake har file compile karna hoga isilie
    Earlier : java -d out Main.java    Now : javac -d out $(find . -name "*.java")
4. running command is the same = java -cp out Main.java

5. Structure : 
    models + strategies (dono ke alag alag subfolder)
    Main.java (Main alag se bahar)
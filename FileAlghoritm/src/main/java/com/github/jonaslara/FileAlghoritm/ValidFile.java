package com.github.jonaslara.FileAlghoritm;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class ValidFile {
    
    public Boolean isValidFile(String path){
        Path pathOfFile = Paths.get(path);
        Boolean result = Files.exists(pathOfFile) && !Files.isDirectory(pathOfFile);
        return result;
    }
}

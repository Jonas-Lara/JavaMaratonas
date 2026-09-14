package com.github.jonaslara.FileAlghoritm;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Base64;

/**
 * @author Jonas
 * FileBase64
 */
public class FileBase64 implements FileBase64Interface {

    @Override
    public String getBase64(String path) throws IOException {
        Path pathTofile = Paths.get(path);
        byte[] bytes = Files.readAllBytes(pathTofile);    
        String base64 = Base64.getEncoder().encodeToString(bytes);
        return  base64;
    }

    @Override
    public String getBase64(byte[] bytes) {
        String base64 = Base64.getEncoder().encodeToString(bytes);
        return  base64;
    }

}

package com.github.jonaslara.FileAlghoritm;

import java.io.IOException;

public interface FileBase64Interface {

    public String getBase64(String path) throws IOException;
    public String getBase64(byte[] bytes);
}

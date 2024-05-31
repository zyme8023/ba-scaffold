package com.wt.scaffold.config.prop;

import lombok.Data;
import org.springframework.context.annotation.Configuration;

import java.io.File;

@Data
public class FileProp  {

    private String savePath;
    private String source;
    private String fullPath;

    public void init(){
        File files = new File(savePath);
        files.mkdirs();
    }

}

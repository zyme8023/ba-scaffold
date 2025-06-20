package com.wt.admin.config.prop;

import lombok.Data;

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

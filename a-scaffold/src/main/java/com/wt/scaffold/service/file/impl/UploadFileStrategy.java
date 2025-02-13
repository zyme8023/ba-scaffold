package com.wt.scaffold.service.file.impl;

import com.aizuda.easy.security.code.BasicCode;
import com.wt.scaffold.domain.vo.UserVO;
import com.wt.scaffold.service.file.UploadFileService;
import com.wt.scaffold.util.AssertUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class UploadFileStrategy {

    private Map<String, UploadFileService> fileMap = new ConcurrentHashMap<>();

    @Autowired
    public UploadFileStrategy(Map<String, UploadFileService> fileMap) {
        this.fileMap = fileMap;
    }

    public boolean exec(String path, MultipartFile file, Map<String, String[]> map, UserVO userVO){
        AssertUtil.List.isEmpty(map.get("class"), BasicCode.BASIC_CODE_404);
        AssertUtil.objIsNull(fileMap.get(map.get("class")[0]), BasicCode.BASIC_CODE_404);
        return fileMap.get(map.get("class")[0]).exec(path,file,map,userVO);
    }

    public boolean batchExec(List<String> path, MultipartFile[] file, Map<String, String[]> map, UserVO userVO){
        AssertUtil.List.isEmpty(map.get("class"), BasicCode.BASIC_CODE_404);
        AssertUtil.objIsNull(fileMap.get(map.get("class")[0]), BasicCode.BASIC_CODE_404);
        return fileMap.get(map.get("class")[0]).batchExec(path,file,map,userVO);
    }

    public void execAll(String path,MultipartFile file,Map<String, String[]> map,UserVO userVO){
        for (UploadFileService uploadFileService : fileMap.values()) {
            uploadFileService.exec(path,file,map,userVO);
        }
    }

}

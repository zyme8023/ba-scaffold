package com.wt.admin.service.file;

import com.wt.admin.domain.vo.UserVO;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

public interface UploadFileService {

    default boolean exec(String path, MultipartFile file, Map<String, String[]> map, UserVO userVO){
        return true;
    };

    default boolean batchExec(List<String> path, MultipartFile[] file, Map<String, String[]> map, UserVO userVO){
        return true;
    };

}

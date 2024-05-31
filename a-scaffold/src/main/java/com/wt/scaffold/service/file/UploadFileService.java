package com.wt.scaffold.service.file;

import com.wt.scaffold.domain.vo.UserVO;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

public interface UploadFileService {

    boolean exec(String path, MultipartFile file, Map<String, String[]> map, UserVO userVO);

}

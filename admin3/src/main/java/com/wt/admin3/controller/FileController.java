package com.wt.admin3.controller;

import com.aizuda.easy.security.domain.Rep;
import com.aizuda.easy.security.exp.impl.BasicException;
import com.wt.admin3.service.file.FileService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import jakarta.annotation.Resource;
import java.io.IOException;
import java.util.List;


@RequestMapping("file")
@RestController
@Slf4j
public class FileController {

    @Resource
    private FileService fileService;

    @PostMapping("/toLocal")
    public Rep<String> uploadLocal(@RequestParam("file") MultipartFile file, @RequestParam("path") String path, HttpServletRequest httpServletRequest) throws IOException {
        return Rep.ok(fileService.uploadLocal(file,path,httpServletRequest));
    }
    @PostMapping("/uploadStrategy")
    public Rep<String> uploadStrategy(@RequestParam("file") MultipartFile file,@RequestParam("path") String path,HttpServletRequest httpServletRequest ) throws IOException, BasicException {
        return Rep.ok(fileService.uploadStrategy(file, path, httpServletRequest));
    }



    @PostMapping("/uploadLocalBatch")
    public Rep<List<String>> uploadLocalBatch(@RequestParam("file") MultipartFile[] file, @RequestParam("path") String path, HttpServletRequest httpServletRequest) {
        return Rep.ok(fileService.uploadLocalBatch(file, path, httpServletRequest));
    }
    @PostMapping("/uploadStrategyBatch")
    public Rep<List<String>> uploadStrategyBatch(@RequestParam("file") MultipartFile[] file, @RequestParam("path") String path, HttpServletRequest httpServletRequest ) throws IOException, BasicException {
        return Rep.ok(fileService.uploadStrategyBatch(file, path, httpServletRequest));
    }

}

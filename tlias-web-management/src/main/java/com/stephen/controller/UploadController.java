package com.stephen.controller;


import com.stephen.pojo.Result;
import com.stephen.utils.AliyunOSSOperator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@Slf4j
@RestController
public class UploadController {

    @Autowired
    private AliyunOSSOperator aliyunOSSOperator;

    /*本地磁盘存储方案*/
    /*@PostMapping("/upload")
    public Result upload(String name, Integer age, MultipartFile file) throws IOException {
        log.info("接收参数:{},{},{}",name,age,file);
        //获取原始文件名和类型
        String originalFilename = file.getOriginalFilename();
        String suffix = originalFilename.substring(originalFilename.lastIndexOf("."));

        //获取UUID
        String newFileName = UUID.randomUUID().toString()+suffix;
        //保存文件
        file.transferTo(new File("D:/images/"+newFileName));
        return Result.success();
    }*/
    /*本地磁盘存储方案*/
    @PostMapping("/upload")
    public Result upload(MultipartFile file) throws Exception {
        log.info("文件上传:{}",file.getOriginalFilename());
        //将文件交给oss存储管理,获得访问路径url
        String url = aliyunOSSOperator.upload(file.getBytes(), file.getOriginalFilename());
        log.info("文件上传OSS,url:{}",url);

        return Result.success(url);
    }
}

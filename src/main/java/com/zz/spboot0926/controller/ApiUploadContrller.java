package com.zz.spboot0926.controller;

import com.zz.spboot0926.config.R;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("api")
public class ApiUploadContrller {
    @Value("${uploadPath}")
    private String uploadPath;
    @PostMapping("upload")
    public R upload(MultipartFile file) throws IOException {
        String fileName = file.getOriginalFilename();
        String suffix = fileName.substring(fileName.lastIndexOf("."));
        String newFileName = UUID.randomUUID() + suffix;
        //保存到哪里
        file.transferTo(new File(uploadPath + newFileName));
        return R.builder().data(newFileName).build();
    }

    @PostMapping("wangeditor")
    public Map wangeditor(MultipartFile file) throws IOException {
        String fileName = file.getOriginalFilename();
        String suffix = fileName.substring(fileName.lastIndexOf("."));
        String newFileName = UUID.randomUUID() + suffix;
        //保存到哪里
        file.transferTo(new File(uploadPath + newFileName));

        Map<String,Object> map = new HashMap<>();
        map.put("url", "/uploads/" + newFileName);

        Map<String, Object> result = new HashMap<String, Object>();
        result.put("errno", 0);
        result.put("data", map);
        /*
        {
            errno:0,
            data :{
                    url:''
        }
         */
        return result;
    }
}

package com.devesh.product.configuration;


import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.devesh.product.dto.Res.FileRes;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Map;

@RestController
@RequestMapping("/file")
public class FileController {


    @Autowired
    private Cloudinary cloudinary;


    @PostMapping("/upload")
    public ResponseEntity<FileRes> uploadFile(@RequestParam("file") MultipartFile file) throws IOException {
        Map uploadfile=cloudinary.uploader().upload(file.getBytes(), ObjectUtils.asMap());

        System.out.println( uploadfile.entrySet());
        String url= (String) uploadfile.get("url");
        String name= (String) uploadfile.get("name");
        FileRes fileRes=new FileRes(name, LocalDateTime.now(),url);

        return new ResponseEntity<>(fileRes, HttpStatus.OK);
    }

}

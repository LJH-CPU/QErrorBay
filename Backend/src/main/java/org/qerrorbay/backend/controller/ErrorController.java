package org.qerrorbay.backend.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.qerrorbay.backend.pojo.Error;
import org.qerrorbay.backend.pojo.Result;
import org.qerrorbay.backend.pojo.User;
import org.qerrorbay.backend.sevice.ErrorServiceImpl;
import org.qerrorbay.backend.util.AliOssUtil;
import org.qerrorbay.backend.util.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartResolver;


@Slf4j
@RestController
public class ErrorController {
    // 前端发送请求，controller接受前端发送的处理请求
    // 自动注入实现类对象到这接口里面
    @Autowired
    private ErrorServiceImpl ErrorService; //调用接口
 @PostMapping("/adderror")
public Result adderror(@RequestParam String title,
                       @RequestParam String desc,
                       @RequestParam(required = false) String tags,
                       @RequestParam("img") MultipartFile img ,
                       HttpServletRequest request) {
    try {
        // 从JWT中获取用户信息
        String jwt = request.getHeader("Authorization");
        if (jwt != null && jwt.startsWith("Bearer ")) {
            jwt = jwt.substring(7); // 移除 "Bearer " 前缀
        }

        Claims claims = JwtUtils.parseJWT(jwt);
        String phoneId = (String) claims.get("id"); // 从JWT中获取手机号

        System.out.println("手机号: " + phoneId);

        // 查看img文件内容
        log.info("文件名称: {}", img.getOriginalFilename());
        log.info("文件大小: {} bytes", img.getSize());
        log.info("文件类型: {}", img.getContentType());
        log.info("是否为空: {}", img.isEmpty());
        // 构建 Error 对象
        Error error = new Error();
        error.setTitle(title);
        error.setDescription(desc);
        error.setImg(img);
        error.setPhoneId(phoneId);

        // 处理 tags
        if (tags != null && !tags.isEmpty()) {
            ObjectMapper objectMapper = new ObjectMapper();
            String[] tagArray = objectMapper.readValue(tags, String[].class);
            error.setTags(tagArray);
        }

        // TODO: 实现文件上传到阿里云OSS的逻辑
         String fileUrl = AliOssUtil.upload(img);
         error.setImgUrl(fileUrl);
        System.out.println("---------------"+error.getImgUrl());
        log.info("接收到错题信息: {}", error);
        ErrorService.adderror(error);



        return Result.success();
    } catch (Exception e) {
        log.error("文件上传失败", e);
        return Result.error("文件上传失败");
    }
}



}

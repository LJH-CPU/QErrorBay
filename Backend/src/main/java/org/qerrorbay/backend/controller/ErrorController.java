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
    private ErrorServiceImpl errorService; //调用接口
    @PostMapping("/adderror")
    public Result adderror(@RequestParam String title,
                           @RequestParam String desc,
                           @RequestParam String answer,
                           @RequestParam(required = false) String tags,
                           @RequestParam("img") MultipartFile img,
                           HttpServletRequest request) {

        try {
            String jwt = request.getHeader("Authorization");
            if (jwt != null && jwt.startsWith("Bearer ")) {
                jwt = jwt.substring(7);
            }
            Claims claims = JwtUtils.parseJWT(jwt);
            String phoneId = (String) claims.get("id");

            // 1. 空文件直接拒绝
            if (img == null || img.isEmpty()) {
                return Result.error("请上传图片");
            }

            // 2. 上传到 OSS
            String fileUrl = AliOssUtil.upload(img);

            // 3. 组装 pojo
            Error error = new Error();
            error.setTitle(title);
            error.setDescription(desc);
            error.setAnswer(answer);
            error.setImgUrl(fileUrl);
            error.setPhoneId(phoneId);

            if (tags != null && !tags.isEmpty()) {
                error.setTags(new ObjectMapper().readValue(tags, String[].class));
            }

            // 4. 落库
            errorService.adderror(error);   // 注意方法名大小写统一
            return Result.success();
        } catch (Exception e) {
            log.error("adderror 异常", e);
            return Result.error(e.getMessage());  // 让前端看到真实原因
        }
    }

    @GetMapping("/getErrorPage")
    public Result getErrorPage(HttpServletRequest request) {

        String jwt = request.getHeader("Authorization");
        if (jwt != null && jwt.startsWith("Bearer ")) {
            jwt = jwt.substring(7);
        }
        Claims claims = JwtUtils.parseJWT(jwt);
        String phoneId = (String) claims.get("id");
        log.info("获取错题的列表");
        return Result.success(errorService.getErrorList(phoneId));
    }

}





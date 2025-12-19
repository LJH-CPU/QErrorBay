package org.qerrorbay.backend.controller;

import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.qerrorbay.backend.pojo.Result;
import org.qerrorbay.backend.sevice.ErrorStatisticsImpl;
import org.qerrorbay.backend.util.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
public class StatisticsController {

    @Autowired
    private ErrorStatisticsImpl errorStatistics; //调用接口
    @GetMapping("/getErrorStatistics")
    public Result getErrorStatistics(HttpServletRequest request) {

        String jwt = request.getHeader("Authorization");
        if (jwt != null && jwt.startsWith("Bearer ")) {
            jwt = jwt.substring(7);
        }
        Claims claims = JwtUtils.parseJWT(jwt);
        String phoneId = (String) claims.get("id");
        log.info("获取错题的列表");
        return Result.success(errorStatistics.getErrorStatistics(phoneId));
    }


}

package org.qerrorbay.backend.controller;

import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.qerrorbay.backend.pojo.Result;
import org.qerrorbay.backend.pojo.SubmitAnswer;
import org.qerrorbay.backend.sevice.SubmitAnswerServiceImpl;
import org.qerrorbay.backend.util.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@Slf4j
@RestController
public class SubmitAnswerController{

    @Autowired
    private SubmitAnswerServiceImpl submitAnswerService; //调用接口
    @PostMapping("/getAnswer")
    public Result getAnswer(@RequestBody SubmitAnswer dto,
                            HttpServletRequest request ) {
        String jwt = request.getHeader("Authorization");
        Claims claims = JwtUtils.parseJWT(jwt);
        String phoneId = (String) claims.get("id");
        SubmitAnswer submitAnswer = new SubmitAnswer();
        int id = dto.getId();
        String userAnswer = dto.getUserAnswer();
        String solution = dto.getSolution();
        submitAnswer.setId(id);
        submitAnswer.setUserAnswer(userAnswer);
        submitAnswer.setSolution(solution);
        submitAnswerService.submitAnswer(phoneId,submitAnswer);
        return Result.success();
    }


}

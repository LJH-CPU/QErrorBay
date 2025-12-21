package org.qerrorbay.backend.sevice;

import lombok.extern.slf4j.Slf4j;
import org.qerrorbay.backend.mapper.errorMapper;
import org.qerrorbay.backend.mapper.submitAnswer;
import org.qerrorbay.backend.pojo.SubmitAnswer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Slf4j
@Service
public class SubmitAnswerService implements  SubmitAnswerServiceImpl{
    @Autowired
    private submitAnswer submitAnswer;
    @Override
    public void submitAnswer(String phoneId, SubmitAnswer answer) {
        log.info("用户提交答案：{}", answer);
        // 提交的时间
        answer.setUpdate_at(LocalDateTime.now());
        submitAnswer.submitAnswer(phoneId, answer);
    }
}

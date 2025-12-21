package org.qerrorbay.backend.pojo;

import lombok.Data;
import lombok.extern.slf4j.Slf4j;

import java.time.LocalDateTime;

@Slf4j
@Data
public class SubmitAnswer {

    private int Id;
    private String userAnswer;
    private String solution;
    private LocalDateTime update_at;

}

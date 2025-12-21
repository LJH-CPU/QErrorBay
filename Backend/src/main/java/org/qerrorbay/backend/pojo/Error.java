package org.qerrorbay.backend.pojo;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

@Data
public class Error {
    private String title;
    private String description;
    private String answer;
    private String imgUrl;
    private String[] tags;
    private MultipartFile img;
    private String phoneId;
    private String tagsJson;
    private String id;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private int number;
}

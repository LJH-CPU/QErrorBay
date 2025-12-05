package org.qerrorbay.backend.pojo;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;

@Data
public class Error {
    private String title;
    private String description;
    private String imgUrl;
    private String[] tags;
    private MultipartFile img;
    private String phoneId;
    private String tagsJson;
    private String id;
}

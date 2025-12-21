package org.qerrorbay.backend.pojo;

import io.micrometer.common.util.StringUtils;
import lombok.Data;

@Data
public class ErrorReturn {
    int id;
    String title;
    String description;
    String answer;
    String img;
    String[] tags;
    String tagsArray;
    String link;
    int number;
}

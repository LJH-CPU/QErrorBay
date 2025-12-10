package org.qerrorbay.backend.pojo;

import lombok.Data;

@Data
public class ErrorReturn {
    int id;
    String title;
    String description;
    String img;
    String link;
}

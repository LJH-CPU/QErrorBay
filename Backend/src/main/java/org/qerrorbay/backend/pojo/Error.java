package org.qerrorbay.backend.pojo;

import lombok.Data;

import java.io.File;

@Data
public class Error {
    private String title;
    private String desc;
    private String img;
    private String[] tags;

}

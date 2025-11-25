package org.qerrorbay.backend.pojo;

import lombok.Data;
import org.springframework.stereotype.Component;


@Data
@Component
public class User {
    private String phoneId;
    private String username;
    private String password;
    private String token;
}

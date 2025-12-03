package org.qerrorbay.backend.sevice;

import lombok.extern.slf4j.Slf4j;
import org.qerrorbay.backend.mapper.loginMapper;
import org.qerrorbay.backend.pojo.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Slf4j
@Service
public class ErrorService  implements ErrorServiceImpl {
    @Autowired
    private loginMapper loginMapper;
    public void addUser(User  user) {

        loginMapper.insert(user);
    }
    public User getUser(String phoneId) {
        log.info("用户登录：{}", phoneId);

        return loginMapper.getUser(phoneId);
    }

}

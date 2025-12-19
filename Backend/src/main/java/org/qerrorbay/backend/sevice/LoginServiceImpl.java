package org.qerrorbay.backend.sevice;

import org.qerrorbay.backend.pojo.User;


public interface LoginServiceImpl {
    public void addUser(User user);
    public User getUser(String phoneId);


}

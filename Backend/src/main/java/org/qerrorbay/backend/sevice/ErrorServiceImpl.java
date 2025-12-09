package org.qerrorbay.backend.sevice;

import org.qerrorbay.backend.pojo.Error;

public interface ErrorServiceImpl {

    void adderror(Error error);

    Error[] getErrorList(String PhoneId);
}

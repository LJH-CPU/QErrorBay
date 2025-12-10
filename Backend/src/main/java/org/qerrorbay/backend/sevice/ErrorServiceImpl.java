package org.qerrorbay.backend.sevice;

import org.qerrorbay.backend.pojo.Error;
import org.qerrorbay.backend.pojo.ErrorReturn;

public interface ErrorServiceImpl {

    void adderror(Error error);

    ErrorReturn[] getErrorList(String PhoneId);
}

package org.qerrorbay.backend.sevice;

import org.qerrorbay.backend.pojo.Statistics;

public interface ErrorStatisticsImpl {

    Statistics getErrorStatistics(String phoneId);
}

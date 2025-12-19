package org.qerrorbay.backend.sevice;

import lombok.extern.slf4j.Slf4j;
import org.qerrorbay.backend.mapper.errorStatisticsMapper;
import org.qerrorbay.backend.pojo.Statistics;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class ErrorStatistics implements  ErrorStatisticsImpl{

    @Autowired
    private errorStatisticsMapper errorStatisticsMapper;
    @Override
    public Statistics getErrorStatistics(String phoneId) {
        log.info("用户获取错题统计信息: {}", phoneId);
        return errorStatisticsMapper.getStatistics(phoneId);
    }
}

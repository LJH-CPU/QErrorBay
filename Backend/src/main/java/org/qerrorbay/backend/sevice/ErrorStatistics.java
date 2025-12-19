package org.qerrorbay.backend.sevice;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.qerrorbay.backend.mapper.errorStatisticsMapper;
import org.qerrorbay.backend.pojo.Statistics;
import org.qerrorbay.backend.pojo.TagCount;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@Service
public class ErrorStatistics implements ErrorStatisticsImpl {

    @Autowired
    private errorStatisticsMapper errorStatisticsMapper;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public Statistics getErrorStatistics(String phoneId) {
        log.info("用户获取错题统计信息: {}", phoneId);

        /* 1. 三个计数 */
        Map<String, Long> countMap = errorStatisticsMapper.getThreeCount(phoneId);

        /* 2. 标签统计 */
        List<TagCount> tagCounts = parseAndCountTags(errorStatisticsMapper.getTagsByPhone(phoneId));

        /* 3. 拼装 */
        Statistics stat = new Statistics();
        stat.setErrorNumber(countMap.getOrDefault("errorNumber", 0L).intValue());
        stat.setErrorCompletion(countMap.getOrDefault("errorCompletion", 0L).intValue());
        stat.setTodayError(countMap.getOrDefault("todayError", 0L).intValue());
        stat.setFakeData(tagCounts);

        log.info("返回统计结果: {}", stat);
        System.out.println( "___________________________________"+stat.getFakeData());
        return stat;
    }

    private List<TagCount> parseAndCountTags(List<String> tagsJsonList) {
        Map<String, Long> counter = new HashMap<>();
        tagsJsonList.forEach(json -> {
            try {
                if (json == null) return;
                String[] tags = objectMapper.readValue(json, String[].class);
                for (String t : tags) counter.merge(t, 1L, Long::sum);
            } catch (Exception e) {
                log.warn("解析 tags 失败: {}", json, e);
            }
        });
        return counter.entrySet()
                .stream()
                .map(e -> new TagCount(e.getKey(), e.getValue()))
                .collect(Collectors.toList());
    }
}
package org.qerrorbay.backend.sevice;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.qerrorbay.backend.mapper.errorMapper;
import org.qerrorbay.backend.pojo.Error;
import org.qerrorbay.backend.pojo.ErrorReturn;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.View;

import java.time.LocalDateTime;
import java.util.Arrays;

@Slf4j
@Service
public class ErrorService implements ErrorServiceImpl {
    @Autowired
    private errorMapper errorMapper;
    @Autowired
    private View error;

    @Override
    public void adderror(Error error) {
        // 将 tags 数组转换为 JSON 字符串
        try {
            if (error.getTags() != null && error.getTags().length > 0) {
                ObjectMapper objectMapper = new ObjectMapper();
                String tagsJson = objectMapper.writeValueAsString(error.getTags());
                error.setTagsJson(tagsJson); // 设置 tagsJson 字段用于数据库存储

            } else {
                // 如果没有标签，设置为空数组的 JSON
                error.setTagsJson("[]");
            }
        } catch (Exception e) {
            log.error("转换 tags 失败", e);
            // 设置默认值避免空值
            error.setTagsJson("[]");
        }

        // 给错题添加上传的时间
        error.setCreatedAt(LocalDateTime.now());

        log.info("发给mapper接收到错题信息: {}", error);

        // 调用 mapper, 给数据库添加错题
        errorMapper.addError( error.getTitle(), error.getDescription(), error.getAnswer(), error.getImgUrl(), error.getTagsJson(), error.getPhoneId(),error.getCreatedAt(),error);
        errorMapper.updateLink(Long.valueOf(error.getId()));
    }

    @Override
    public ErrorReturn[] getErrorList(String phoneId) {
        log.info( "用户获取错题列表: {}", phoneId);
        ErrorReturn [] errorReturns = errorMapper.getErrorList(phoneId);
        // 将 tagsArray 字符串切割转换为数组，赋值给 tags
       // 使用 ObjectMapper 反序列化 tagsArray 字符串为 String[]
        for (ErrorReturn errorReturn : errorReturns){
            ObjectMapper objectMapper = new ObjectMapper();
            try {
                if (errorReturn.getTagsArray() != null) {
                    String[] tags = objectMapper.readValue(errorReturn.getTagsArray(), String[].class);
                    errorReturn.setTags(tags);
                } else {
                    errorReturn.setTags(new String[0]); // 默认空数组
                }
            } catch (Exception e) {
                log.error("解析 tags 失败", e);
                errorReturn.setTags(new String[0]); // 出错时设为空数组
            }
            errorReturn.setTagsArray(null);
        }
        log.info("用户获取错题列表成功: {}", errorReturns);


        return errorReturns ;
    }
}


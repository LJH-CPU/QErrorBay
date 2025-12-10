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
        errorMapper.addError( error.getTitle(), error.getDescription(), error.getImgUrl(), error.getTagsJson(), error.getPhoneId(),error.getCreatedAt(),error);
        errorMapper.updateLink(Long.valueOf(error.getId()));
    }

    @Override
    public ErrorReturn[] getErrorList(String phoneId) {
        log.info( "用户获取错题列表: {}", phoneId);
        return errorMapper.getErrorList(phoneId);
    }
}


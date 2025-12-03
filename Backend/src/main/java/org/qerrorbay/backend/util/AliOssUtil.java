package org.qerrorbay.backend.util;

import com.aliyun.oss.*;
import com.aliyun.oss.common.auth.CredentialsProviderFactory;
import com.aliyun.oss.common.auth.EnvironmentVariableCredentialsProvider;
import com.aliyun.oss.common.comm.SignVersion;
import com.aliyun.oss.model.CannedAccessControlList;
import com.aliyun.oss.model.ObjectMetadata;
import com.aliyun.oss.model.PutObjectRequest;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDate;
import java.util.UUID;

public class AliOssUtil {

    // 常量一次定义
    private static final String ENDPOINT   = "https://oss-cn-beijing.aliyuncs.com";
    private static final String REGION     = "cn-beijing";
    private static final String BUCKET     = "qerror-bay";
    private static final long   EXPIRE_SEC = 3600 * 1000; // 1h 临时链接

    // 单例客户端
    private static final OSS OSS_CLIENT;
    static {
        try {
            EnvironmentVariableCredentialsProvider provider =
                    CredentialsProviderFactory.newEnvironmentVariableCredentialsProvider();
            ClientBuilderConfiguration cfg = new ClientBuilderConfiguration();
            cfg.setSignatureVersion(SignVersion.V4);
            OSS_CLIENT = OSSClientBuilder.create()
                    .endpoint(ENDPOINT)
                    .credentialsProvider(provider)
                    .clientConfiguration(cfg)
                    .region(REGION)
                    .build();
        } catch (Exception e) {
            throw new RuntimeException("OSS 客户端初始化失败", e);
        }
    }

    /**
     * 上传 MultipartFile，返回可访问的外网 URL
     * 目录按日期分，文件名用 UUID 防重复
     */
    public static String upload(MultipartFile file) throws IOException {
        String original = file.getOriginalFilename();
        String suffix = original == null ? "" : original.substring(original.lastIndexOf('.'));
        String objectName = "error/" + LocalDate.now() + "/" + UUID.randomUUID() + suffix;

        // 上传
        try (InputStream in = file.getInputStream()) {
            // 如果想让这张图片永久公开，加一行 ObjectMetadata
            ObjectMetadata meta = new ObjectMetadata();
            meta.setObjectAcl(CannedAccessControlList.PublicRead); // 公共读
            PutObjectRequest req = new PutObjectRequest(BUCKET, objectName, in, meta);
            OSS_CLIENT.putObject(req);
        }

        // 直接拼永久外链
        return "https://" + BUCKET + "." + ENDPOINT.substring(8) + "/" + objectName;
    }
}
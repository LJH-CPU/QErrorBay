# 拾错题海个人练习项目 - 需求分析

## 1. 引言
### 1.1 目的
本文档定义《拾错题海（QErrorBay）》个人练手项目的软件需求，明确用户登录、数据共享等核心功能要求，为后续设计、编码、测试提供唯一基准。

### 1.2 读者
自己 或者 未来日后上线时的验收者

---

## 2. 总体描述
### 2.1 产品视角
支持多设备登录、数据共享的 Web 版错题管理工具，后期可无痛迁移到微信小程序。

### 2.2 用户特征
中学生/大学生；具备浏览器使用经验；手机相机 ≥ 800W 像素；有跨设备使用、错题分享需求。

### 2.3 约束  
- 开发周期 8 周，周投入 ≤ 3 h  
- 0 元成本，全部开源组件  
- 支持本地 Docker 一键运行，未来可扩展至公网部署
---

## 3. 功能需求（用例表）

| 编号  | 用户故事                | 验收标准（可测试）                                  |
|-------|-------------------------|-----------------------------------------------------|
| UC-01 | 拍照上传错题            | 上传 ≤ 3s；返回可访问 URL；失败提示明确             |
| UC-02 | 查看错题列表            | 分页加载 ≤ 500ms；支持学科筛选                      |
| UC-03 | 重做并标记结果          | 答题后 1s 更新掌握状态；正确率实时刷新              |
| UC-04 | 艾宾浩斯复习提醒        | 每日 20:00 推送；遗漏率 < 1%                        |
| UC-05 | 导出 PDF 错题本         | 50 题导出 ≤ 5s；文件大小 < 10MB                     |
| UC-06 | 手机号/微信一键登录     | 登录耗时≤2s；登录态保持7天；异地登录有短信提醒      |
| UC-07 | 多设备（手机/电脑）数据同步 | 新增/修改错题后，其他设备≤30s同步；同步失败有重试按钮 |
| UC-08 | 错题集分享给同学        | 生成带有效期（可选1/7天）分享链接；仅被分享者可查看  |

---
## 4. 非功能需求

| 类型  | 指标                                      |
|-------|-------------------------------------------|
| 性能  | 接口 P95 ≤ 800ms；多设备同步时单用户并发请求支持≥3个 |
| 安全  | 本地数据 AES-256 落盘；用户登录密码加盐哈希存储；共享数据加密传输（HTTPS） |
| 可用性| 断电重启 ≤ 5min（Docker 卷恢复）；同步失败有清晰重试引导 |
| 可扩展| 1000 万题时，成本线性 ≤ 1.5 倍              |

---
## 5. 外部接口
- PaddleOCR HTTP `/predict/structure_system` JSON  
- MinIO S3 API `putObject / getObject`  
- 前端 H5 Axios 调用 BaseURL: `http://localhost:8080`
- 微信开放平台 OAuth2.0 登录接口
- 短信服务 API（用于异地登录提醒）

----

## 6. 数据字典（核心字段）

```
Question //问题存储
  qid          bigint     PK
  uid          bigint     FK→User
  img_url      varchar(255)
  plaintext    text
  subject      enum('math','phys','chem'...)
  hash         varchar(64)  UNIQUE
  created_at   datetime
  sync_status  tinyint(1)  // 0-待同步，1-已同步

User //用户表
  uid          bigint     PK
  phone        varchar(20) UNIQUE  // 手机号登录用
  wechat_openid varchar(64) UNIQUE  // 微信登录用
  password_hash varchar(128)  // 密码哈希
  last_login_ip varchar(45)
  last_login_time datetime

Share //分享链接
  sid          bigint     PK
  uid -         bigint     FK→User  // 分享者ID
  question_set_id bigint FK→QuestionSet
  share_url    varchar(255) UNIQUE
  expire_days  tinyint  // 1/7天
  created_at   datetime
  status       tinyint(1)  // 0-有效，1-已失效
```

---

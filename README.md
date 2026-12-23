<div align="center">

# 📚 bookStore · 网上书店

**基于 SSM（Spring + SpringMVC + MyBatis）的 Java Web 网上书店 · 课程设计 / 学习项目**

<img src="https://img.shields.io/badge/Java-8-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="java" />
<img src="https://img.shields.io/badge/Spring-5.1-6DB33F?style=for-the-badge&logo=spring&logoColor=white" alt="spring" />
<img src="https://img.shields.io/badge/MyBatis-3.x-C71A36?style=for-the-badge" alt="mybatis" />
<img src="https://img.shields.io/badge/JSP-JSTL-FF5E1A?style=for-the-badge" alt="jsp" />
<img src="https://img.shields.io/badge/MySQL-5.7-4479A1?style=for-the-badge&logo=mysql&logoColor=white" alt="mysql" />
<img src="https://img.shields.io/badge/Tomcat-9-F8D847?style=for-the-badge&logo=apachetomcat&logoColor=141321" alt="tomcat" />

</div>

## 📖 项目简介

一个比较传统的 **SSM 架构网上书店**：前台给顾客浏览、搜索、加购、下单，后台给管理员维护图书、订单和公告。项目结构清晰，Controller / Service / DAO 分层规范，适合作为学习 SSM 整合、JSP 视图开发、拦截器与分页标签的入门参考。

## ✨ 功能模块

### 前台（client）

- 🏠 首页展示（最新公告 + 热门图书推荐）
- 🔍 按分类、书名查询图书，查看图书详情
- 🛒 购物车（基于 Session 实现）：添加、修改数量、移除、清空
- 📦 提交订单、确认收货信息、订单列表与订单详情
- 💳 在线支付（接入**支付宝沙箱**，可配置为自己的沙箱参数）
- 👤 用户注册、登录、注销、自动登录 / 记住我、个人资料修改
- ✉️ 注册邮件激活（163 SMTP，需配置自己的邮箱授权码）
- 🔐 登录拦截器、图形验证码（`CheckImageServlet`）
- 📄 自定义分页标签（`PagerTag` + `PageModel`）

### 后台（admin）

- 🔑 管理员登录 / 注销，权限校验（超级管理员可访问）
- 📚 图书管理：列表、新增、编辑、删除、封面上传、下载
- 📑 订单管理：订单列表、订单详情、删除订单
- 📢 公告管理：公告列表、新增、编辑、删除
- 🔒 `LoginFilter` 后台登录拦截

## 🧱 技术栈

| 分类 | 技术 |
| :--- | :--- |
| 后端框架 | Spring 5.1.4、Spring MVC、MyBatis 3.x |
| 视图层 | JSP、JSTL、自定义标签、jQuery、Bootstrap |
| 数据库 | MySQL 5.7（`mysql-connector-java 5.1.6`） |
| 支付 / 邮件 | 支付宝沙箱 SDK（`alipay-sdk-java`）、JavaMail（163 SMTP） |
| 构建 / 运行 | Maven（war 包）、Tomcat 8.5 / 9、JDK 8 |

## 📁 目录结构

```text
bookstore-ssm/
├── bookstore.sql                      # 数据库脚本（库名：bookstore）
├── pom.xml
└── src/main/
    ├── java/com/bookStore/
    │   ├── admin/                     # 后台：admin / notice / order / product + 登录过滤器
    │   ├── client/                    # 前台：user / product / order
    │   ├── commons/beans/             # 实体：User、Product、Order、Orderitem、Cart、Notice
    │   └── utils/                     # 支付宝、邮件、验证码、分页、ID 工具
    ├── resources/                     # spring-*.xml、mybatis.xml、jdbc.properties、log4j
    └── webapp/                        # JSP 页面（admin/、client/）与静态资源
```

## 🚀 快速开始

### 1. 准备环境

- JDK 8（`pom.xml` 编译级别为 1.7，高版本 JDK 建议切回 8）
- Maven 3.x
- MySQL 5.7（使用 MySQL 8 需升级驱动并修改连接 URL，见下方说明）
- Tomcat 8.5 / 9.x
- IDEA（推荐）或 Eclipse

### 2. 导入数据库

在 MySQL 中执行 `bookstore.sql`，会自动创建 `bookstore` 数据库及初始数据。

### 3. 修改数据库配置

编辑 `src/main/resources/jdbc.properties`，改成自己的账号密码：

```properties
jdbc.url=jdbc:mysql://localhost:3306/bookstore?useUnicode=true&characterEncoding=utf-8
jdbc.user=root
jdbc.password=root
```

### 4. 配置邮件与支付（可选）

- **已脱敏**：`AlipayConfig.java` 中的 APPID / 商户私钥 / 支付宝公钥，以及 `MailUtils.java` 中的 163 邮箱账号 / 授权码，均已替换为占位符（`YOUR_...`）。
- 不使用支付：保持占位符即可，点击支付会失败但不影响其他功能。
- 使用支付：到支付宝开放平台（沙箱）申请参数填入 `AlipayConfig.java`。
- 使用注册功能：在 `MailUtils.java` 中填入自己的 163 邮箱账号和 SMTP 授权码（不是登录密码）。

> 💡 因为邮件服务默认是占位符，直接走页面注册会失败。想快速体验可以直接用下面的 SQL 建测试账号。

### 5. 启动项目

IDEA 中配置 Tomcat 9，部署 `bookStore:war exploded`，Application context 设为 `/bookStore`，启动后访问：

| 入口 | 地址 |
| :--- | :--- |
| 前台首页 | http://localhost:8080/bookStore/ |
| 后台登录 | http://localhost:8080/bookStore/admin/login/login.jsp |

### 6. 测试账号

数据库原始数据只有普通用户，没有管理员。可直接执行以下 SQL 插入测试账号（`state = 1` 表示已激活）：

```sql
USE `bookstore`;

INSERT INTO `user` (`username`,`PASSWORD`,`gender`,`email`,`telephone`,`introduce`,`activeCode`,`state`,`role`)
VALUES
('admin','123456','男','admin@example.com','13800000000','','',1,'超级管理员'),
('user', '123456','女','user@example.com', '13800000001','','',1,'普通用户');
```

| 角色 | 账号 | 密码 |
| :--- | :--- | :--- |
| 后台管理员 | `admin` | `123456` |
| 前台用户 | `user` | `123456` |

## ⚠️ 注意事项 / 已知问题

- 这是一个 **2019 年前后风格的课程练习项目**，技术栈较老（JSP + Spring 5 + jQuery），适合学习原理，不建议直接作为正式项目或毕业设计提交。
- 使用 **MySQL 8** 时，`mysql-connector-java 5.1.6` 可能连不上：把 `pom.xml` 中驱动升级到 `8.0.x`，并将 `jdbc.properties` 改为 `jdbc.dr=com.mysql.cj.jdbc.Driver`，URL 加上 `useSSL=false&serverTimezone=Asia/Shanghai&allowPublicKeyRetrieval=true`。
- 激活链接在 `UserServiceImpl.java` 中写死了 `/bookStore_war/` 路径，若上下文不是这个需要自行修改。
- 原始数据中的商品图片位于 `src/main/webapp/productImg/`，若图片缺失属正常（老项目素材未完整保留）。
- 仓库已剔除 `target/` 等编译产物和 IDE 配置。

## 📜 声明

- 本项目为个人在校期间的课程练习整理存档，**仅供学习交流**，请勿直接用于商业用途或原样提交毕业设计。
- 项目中部分页面模板、静态资源来自网络公开教程，版权归原作者所有；如有冒犯请联系删除。
- 原始配置中涉及第三方的密钥、邮箱账号等敏感信息已在上传前移除并替换为占位符。

## ☕ 支持一下

<p align="center">
  <i>代码不易，如果这个项目帮到了你，欢迎请我喝杯咖啡、给我加个油 ⚡</i>
</p>

<p align="center">
  <img src="./assets/reward-code.png" width="190" alt="微信赞赏码" />
</p>

<p align="center">
  <sub>📱 微信扫一扫 · 金额随意 · 感谢每一份支持 💛</sub>
</p>

---

<div align="center"><sub>整理自早期课程练习 · 仓库维护：<a href="https://github.com/zcs44944">zcs44944</a></sub></div>

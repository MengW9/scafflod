# scafflod

Spring Boot Web 通用基础脚手架，方便快速启动新项目。

## 已集成技术

- Spring Boot Web / Spring Aspects
- MyBatis + MyBatis Generator（逆向工程插件 `mybatis-generator-maven-plugin`）
- Druid 连接池（`druid-spring-boot-starter`）
- MySQL & SQLite（`sqlite-jdbc`）
- Fastjson / Lombok

## 目录结构

```text
.
├── pom.xml                # Maven 依赖与代码生成插件配置
├── db/test.db             # SQLite 示例数据库
├── src/main/              # 脚手架基础代码与配置
└── src/test/              # 测试代码
```

## 使用方式

```bash
git clone https://github.com/MengW9/scafflod.git
mvn spring-boot:run
```

## 变更记录

- `2019-09-26`：集成 MySQL、MyBatis、MyBatis 逆向工程，新增 Lombok 与 RESTful 风格基础配置。
- `2019-12-02`：切换/接入 Druid 数据源。

# Alatka

> Maven 父工程与依赖管理 BOM，用于统一维护`alatka-batch`、`alatka-rule`、`alatka-connection`、`alatka-messages`模块版本。

[![License](https://img.shields.io/badge/License-MIT-blue?style=flat&logo=mit&logoColor=white)](LICENSE)
[![JDK](https://img.shields.io/badge/JDK-17+-orange?style=flat)]()
[![Version](https://img.shields.io/badge/version-2.3.0--jdk17-brightgreen?style=flat)](https://github.com/goGetSomeFries/alatka/tree/master-jdk17)
[![Aliyun Packages](https://img.shields.io/badge/Maven%20Repo-Aliyun%20Packages-orange?logo=alibabacloud)](https://packages.aliyun.com)
[![GitHub Packages](https://img.shields.io/badge/Maven%20Repo-Github%20Packages-2dba4e?logo=github)](https://github.com/goGetSomeFries?tab=packages&repo_name=alatka)
[![Publish Release](https://github.com/goGetSomeFries/alatka/actions/workflows/publish-release.yml/badge.svg)](https://github.com/goGetSomeFries/alatka/actions/workflows/publish-release.yml)
[![Publish Snapshot](https://github.com/goGetSomeFries/alatka/actions/workflows/publish-snapshot.yml/badge.svg)](https://github.com/goGetSomeFries/alatka/actions/workflows/publish-snapshot.yml)

## 制品下载

`alatka`相关制品已上传至 **阿里云制品仓库** 和 **GitHub Packages**，可根据情况自行选择仓库进行配置下载。

1. settings.xml 或 pom.xml 中配置`alatka`仓库地址

    ```xml
    
    <repositories>
        <!-- GitHub Packages -->
        <repository>
            <id>github-packages</id>
            <url>https://maven.pkg.github.com/goGetSomeFries/alatka</url>
            <releases>
                <enabled>true</enabled>
            </releases>
            <snapshots>
                <enabled>true</enabled>
            </snapshots>
        </repository>
   
        <!-- Aliyun Packages -->
        <repository>
            <id>2448467-release-d4LMO3</id>
            <url>https://packages.aliyun.com/maven/repository/2448467-release-d4LMO3</url>
            <releases>
                <enabled>true</enabled>
            </releases>
            <snapshots>
                <enabled>false</enabled>
            </snapshots>
        </repository>
        <repository>
            <id>2448467-snapshot-ZRLB3r</id>
            <url>https://packages.aliyun.com/659e04c2ca53b3c44b212bea/maven/2448467-snapshot-zrlb3r</url>
            <releases>
              <enabled>false</enabled>
            </releases>
            <snapshots>
              <enabled>true</enabled>
            </snapshots>
        </repository>
    </repositories>
    ```

2. settings.xml 配置仓库访问账号密码

   ```xml
   
   <servers>
        <!-- GitHub 密码为 Personal access tokens (PAT)，需申请有 read:packages 权限的 PAT -->
       <server>
           <id>github-packages</id>
           <username>{GitHub Account}</username>
           <password>{GitHub PAT}</password>
       </server>
   
        <!-- Aliyun 账号密码默认提供 -->
        <server>
            <id>2448467-release-d4LMO3</id>
            <username>661f7b16a0522beff388bd5c</username>
            <password>R06ilmt)Ii=j</password>
        </server>
        <server>
            <id>2448467-snapshot-ZRLB3r</id>
            <username>661f7b16a0522beff388bd5c</username>
            <password>R06ilmt)Ii=j</password>
        </server>
   </servers> 
   ```

## JDK 版本说明

> 本项目同时提供 **[JDK 8](https://gitee.com/asuka2001/alatka/tree/master)** 与
> **[JDK 17](https://gitee.com/asuka2001/alatka/tree/master-jdk17)** 两个版本，用于支持 **Spring Boot 2.x / 3.x** 及相关版本；
> 请根据你的运行环境选择对应版本。

## 版本对应关系

| alatka<br>alatka-dependencies<br>alatka-admin-common | alatka-messages | alatka-connection |  alatka-rule   |  alatka-batch  |
|:----------------------------------------------------:|:---------------:|:-----------------:|:--------------:|:--------------:|
|                    `2.3.0-jdk17`                     | `3.25.0-jdk17`  |  `0.25.0-jdk17`   | `2.25.0-jdk17` | `0.12.0-jdk17` |
|                    `2.2.0-jdk17`                     | `3.25.0-jdk17`  |  `0.25.0-jdk17`   | `2.25.0-jdk17` | `0.11.0-jdk17` |
|                    `2.1.0-jdk17`                     | `3.24.0-jdk17`  |  `0.25.0-jdk17`   | `2.24.0-jdk17` | `0.11.0-jdk17` |
|                    `2.0.0-jdk17`                     | `3.23.0-jdk17`  |  `0.25.0-jdk17`   | `2.24.0-jdk17` | `0.11.0-jdk17` |
|                    `1.92.0-jdk17`                    | `3.23.0-jdk17`  |  `0.25.0-jdk17`   | `2.23.0-jdk17` | `0.11.0-jdk17` |
|                    `1.91.0-jdk17`                    | `3.22.0-jdk17`  |  `0.25.0-jdk17`   | `2.23.0-jdk17` | `0.11.0-jdk17` |
|                    `1.90.0-jdk17`                    | `3.21.0-jdk17`  |  `0.25.0-jdk17`   | `2.23.0-jdk17` | `0.11.0-jdk17` |
|                    `1.89.0-jdk17`                    | `3.20.0-jdk17`  |  `0.25.0-jdk17`   | `2.22.0-jdk17` | `0.11.0-jdk17` |
|                    `1.88.0-jdk17`                    | `3.19.0-jdk17`  |  `0.25.0-jdk17`   | `2.22.0-jdk17` | `0.11.0-jdk17` |
|                    `1.87.0-jdk17`                    | `3.18.0-jdk17`  |  `0.25.0-jdk17`   | `2.22.0-jdk17` | `0.11.0-jdk17` |
|                    `1.86.0-jdk17`                    | `3.17.0-jdk17`  |  `0.25.0-jdk17`   | `2.22.0-jdk17` | `0.11.0-jdk17` |
|                    `1.85.0-jdk17`                    | `3.16.0-jdk17`  |  `0.25.0-jdk17`   | `2.22.0-jdk17` | `0.11.0-jdk17` |
|                    `1.84.0-jdk17`                    | `3.16.0-jdk17`  |  `0.25.0-jdk17`   | `2.21.0-jdk17` | `0.11.0-jdk17` |
|                    `1.83.0-jdk17`                    | `3.16.0-jdk17`  |  `0.25.0-jdk17`   | `2.21.0-jdk17` | `0.10.0-jdk17` |
|                    `1.82.0-jdk17`                    | `3.16.0-jdk17`  |  `0.25.0-jdk17`   | `2.21.0-jdk17` | `0.9.0-jdk17`  |
|                    `1.81.0-jdk17`                    | `3.15.0-jdk17`  |  `0.25.0-jdk17`   | `2.21.0-jdk17` | `0.9.0-jdk17`  |
|                    `1.80.0-jdk17`                    | `3.14.0-jdk17`  |  `0.25.0-jdk17`   | `2.20.0-jdk17` | `0.8.0-jdk17`  |
|                    `1.79.0-jdk17`                    | `3.14.0-jdk17`  |  `0.25.0-jdk17`   | `2.20.0-jdk17` | `0.7.0-jdk17`  |
|                    `1.78.0-jdk17`                    | `3.14.0-jdk17`  |  `0.25.0-jdk17`   | `2.20.0-jdk17` | `0.6.0-jdk17`  |
|                    `1.77.0-jdk17`                    | `3.14.0-jdk17`  |  `0.25.0-jdk17`   | `2.20.0-jdk17` | `0.5.0-jdk17`  |
|                    `1.76.0-jdk17`                    | `3.14.0-jdk17`  |  `0.25.0-jdk17`   | `2.19.0-jdk17` | `0.5.0-jdk17`  |
|                    `1.75.0-jdk17`                    | `3.14.0-jdk17`  |  `0.25.0-jdk17`   | `2.19.0-jdk17` | `0.4.0-jdk17`  |
|                    `1.74.0-jdk17`                    | `3.14.0-jdk17`  |  `0.25.0-jdk17`   | `2.19.0-jdk17` | `0.3.0-jdk17`  |
|                    `1.73.0-jdk17`                    | `3.14.0-jdk17`  |  `0.25.0-jdk17`   | `2.18.0-jdk17` | `0.3.0-jdk17`  |
|                    `1.72.0-jdk17`                    | `3.13.0-jdk17`  |  `0.25.0-jdk17`   | `2.17.0-jdk17` | `0.3.0-jdk17`  |
|                    `1.71.0-jdk17`                    | `3.13.0-jdk17`  |  `0.25.0-jdk17`   | `2.17.0-jdk17` | `0.2.0-jdk17`  |
|                    `1.70.0-jdk17`                    | `3.13.0-jdk17`  |  `0.25.0-jdk17`   | `2.17.0-jdk17` | `0.1.0-jdk17`  |
|                    `1.69.0-jdk17`                    | `3.13.0-jdk17`  |  `0.25.0-jdk17`   | `2.17.0-jdk17` |       /        |
|                    `1.68.0-jdk17`                    | `3.12.0-jdk17`  |  `0.25.0-jdk17`   | `2.16.0-jdk17` |       /        |
|                    `1.67.0-jdk17`                    | `3.11.0-jdk17`  |  `0.24.0-jdk17`   | `2.15.0-jdk17` |       /        |
|                    `1.66.0-jdk17`                    | `3.10.0-jdk17`  |  `0.24.0-jdk17`   | `2.15.0-jdk17` |       /        |
|                    `1.65.0-jdk17`                    | `3.10.0-jdk17`  |         /         | `2.15.0-jdk17` |       /        |
|                    `1.64.0-jdk17`                    |  `3.9.0-jdk17`  |         /         | `2.15.0-jdk17` |       /        |
|                    `1.63.0-jdk17`                    |  `3.9.0-jdk17`  |         /         | `2.14.0-jdk17` |       /        |
|                    `1.62.0-jdk17`                    |  `3.9.0-jdk17`  |         /         | `2.13.0-jdk17` |       /        |
|                    `1.61.0-jdk17`                    |  `3.8.0-jdk17`  |         /         | `2.13.0-jdk17` |       /        |
|                    `1.60.0-jdk17`                    |  `3.8.0-jdk17`  |         /         | `2.12.0-jdk17` |       /        |
|                    `1.59.0-jdk17`                    |  `3.7.1-jdk17`  |         /         | `2.12.0-jdk17` |       /        |
|                    `1.58.0-jdk17`                    |  `3.7.1-jdk17`  |         /         | `2.11.0-jdk17` |       /        |
|                    `1.57.0-jdk17`                    |  `3.7.0-jdk17`  |         /         | `2.11.0-jdk17` |       /        |
|                    `1.56.0-jdk17`                    |  `3.7.0-jdk17`  |         /         | `2.10.0-jdk17` |       /        |
|                    `1.55.0-jdk17`                    |  `3.6.0-jdk17`  |         /         | `2.9.1-jdk17`  |       /        |
|                    `1.54.1-jdk17`                    |        /        |         /         | `2.9.1-jdk17`  |       /        |
|                    `1.54.0-jdk17`                    |        /        |         /         | `2.9.0-jdk17`  |       /        |

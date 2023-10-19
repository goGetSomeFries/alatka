## TODO

- validate为验证gateway.yml配置是否完整还是构建组件时是否完整
- JavaUtils
- 默认配置taskExecutor pollerMetadata ...
- bypass
- upstream 多个接收组件
- 封装alatka-gateway-ip.pom alatka-gateway-http.pom ...
- 解析gateway.yml逻辑重构
- 项目结构重构
- 交易欺诈国产化改造ppt

## maven引入方式

### parent引入

parent引入会导入`spring-boot-starter-parent.pom`，使用`spring-boot-starter-parent`中的springboot版本、相关插件、配置及依赖，适用于项目无parent引入的情况。

```
<parent>
    <artifactId>alatka</artifactId>
    <groupId>com.alatka</groupId>
    <version>x.x.x</version>
</parent>
```

### import引入

import引入只会`alatka.pom`和`spring-boot-starter-parent.pom`

``` 
<dependency>
    <artifactId>alatka</artifactId>
    <groupId>com.alatka</groupId>
    <version>x.x.x</version>
    <type>pom</type>
    <scope>import</scope>
</dependency>
```
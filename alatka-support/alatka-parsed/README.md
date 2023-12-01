# 固定格式/8583报文解析工具包

- 支持固定格式和ISO8583报文解析；
- 支持ISO8583子域解析；
- 支持报文域值映射java类型（Boolean/Integer/String/LocalDate/BigDecimal/List/Map...）
- 支持YAML文件、注解、数据库表（待实现）三种配置形式；
- YAML文件、数据库表支持动态配置，可做热更新；

## 一、快速入门

### 1.配置报文格式

#### 1.1.YAML配置

#### 1.2.注解配置

#### 1.3.数据库配置

### 2.打包解包处理

## 二、内部原理

### 


## 三、注意事项

- 报文域类型不支持java原始类型（int/byte/long/short/boolean...）：原始类型有默认值，会影响报文域取值和赋值；
-

## 四、TODO

- 子域解析
    - 与父域同级处理
    - 在父域下级处理
- MessageBuilder实现
- header处理
- ascii bcd binary
    - date number 关系
- bitmap 长度确定
- MessageHolder实现
- pom 优化
- 单元测试

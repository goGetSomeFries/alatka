# 固定格式/8583报文解析工具包

## 一、背景介绍

### 1.写在开头

TODO

### 2.功能概述

- 支持固定格式和ISO8583报文解析；
- 支持ISO8583**子域**及其**嵌套子域**解析；
- 支持报文域值类型**映射java类型**（Boolean/Integer/String/LocalDate/BigDecimal/List/Map/POJO...）
- 支持**YAML文件**、**注解**、**数据库表**（待实现）三种配置形式；
- YAML文件、数据库表支持动态配置，可做热更新；

## 二、快速入门

### 1.报文格式定义配置

以固定格式4118（客户以及账户标签内容交易）报文为例

#### 1.1.YAML配置

##### 1.1.1.YAML文件内容

```yaml
# YAML固定前缀
alatka.parsed:
  # 报文描述/备注
  remark: 客户以及账户标签内容交易
  # 报文类型：fixed/iso
  type: fixed
  # 报文分组，指代机构代码
  group: "0601"
  # 报文代码
  code: 4118
  #报文内容
  message:
    # 请求体
    # domainNo：报文域号/索引号
    # name：报文域名称
    # length：报文域字节长度
    # remark：报文域描述
    # clazz：报文域字段映射java类型
    request:
      - { "domainNo": 1, "name": "trxType", "length": 4, "remark": "交易代码", "clazz": "java.lang.String" }
      - { "domainNo": 2, "name": "retCode", "length": 6, "remark": "响应码", "clazz": "java.lang.String" }
      - { "domainNo": 3, "name": "bnkNbr", "length": 4, "remark": "银行代号", "clazz": "java.lang.String" }
      - { "domainNo": 4, "name": "source", "length": 2, "remark": "交易来源", "clazz": "java.lang.String" }
      - { "domainNo": 5, "name": "brnNo", "length": 6, "remark": "网点代号", "clazz": "java.lang.String" }
      - { "domainNo": 6, "name": "opeNo", "length": 6, "remark": "操作员号", "clazz": "java.lang.String" }
      - { "domainNo": 7, "name": "seqNo", "length": 6, "remark": "流水号", "clazz": "java.lang.Integer" }
      - { "domainNo": 8, "name": "option", "length": 8, "remark": "标志位", "clazz": "java.lang.String" }
      - { "domainNo": 9, "name": "custNbr", "length": 19, "remark": "证件号码", "clazz": "java.lang.String" }
      - { "domainNo": 10, "name": "cardNbr", "length": 19, "remark": "卡号", "clazz": "java.lang.String" }
      - { "domainNo": 11, "name": "tagType", "length": 5, "remark": "标签类型", "clazz": "java.lang.String" }
      - { "domainNo": 12, "name": "tagCode", "length": 4, "remark": "标签代码", "clazz": "java.lang.String" }
      - { "domainNo": 13, "name": "tagInfo", "length": 20, "remark": "标签内容", "clazz": "java.lang.String" }
      - { "domainNo": 14, "name": "resvd", "length": 500, "remark": "保留域", "clazz": "java.lang.String" }
    # 响应体
    response:
      - { "domainNo": 1, "name": "trxType", "length": 4, "remark": "交易代码", "clazz": "java.lang.String" }
      - { "domainNo": 2, "name": "retCode", "length": 6, "remark": "响应码", "clazz": "java.lang.String" }
      - { "domainNo": 3, "name": "bnkNbr", "length": 4, "remark": "银行代号", "clazz": "java.lang.String" }
      - { "domainNo": 4, "name": "source", "length": 2, "remark": "交易来源", "clazz": "java.lang.String" }
      - { "domainNo": 5, "name": "brnNo", "length": 6, "remark": "网点代号", "clazz": "java.lang.String" }
      - { "domainNo": 6, "name": "opeNo", "length": 6, "remark": "操作员号", "clazz": "java.lang.String" }
      - { "domainNo": 7, "name": "seqNo", "length": 6, "remark": "流水号", "clazz": "java.lang.Integer" }
      - { "domainNo": 8, "name": "option", "length": 8, "remark": "标志位", "clazz": "java.lang.String" }
      - { "domainNo": 9, "name": "custNbr", "length": 19, "remark": "证件号码", "clazz": "java.lang.String" }
      - { "domainNo": 10, "name": "cardNbr", "length": 19, "remark": "卡号", "clazz": "java.lang.String" }
      - { "domainNo": 11, "name": "tagType", "length": 5, "remark": "标签类型", "clazz": "java.lang.String" }
      - { "domainNo": 12, "name": "tagCode", "length": 4, "remark": "标签代码", "clazz": "java.lang.String" }
      - { "domainNo": 13, "name": "tagInfo", "length": 20, "remark": "标签内容", "clazz": "java.lang.String" }
      - { "domainNo": 14, "name": "resvd", "length": 500, "remark": "保留域", "clazz": "java.lang.String" }
```

##### 1.1.2.YAML文件名

```text
0601.4118.fixed.yml
```

- **0601**：同`alatka.parsed.group`取值一致
- **4118**：同`alatka.parsed.code`取值一致
- **fixed**：同`alatka.parsed.type`取值一致
- **yml**：文件后缀，指代YAML文件

**注：建议依据以上规则命名YAML文件，方便维护管理，但不强制要求（.fixed.yml后缀除外）。**

#### 1.2.注解配置

##### 1.2.1.请求体定义

```java

@MessageMeta(
        type = MessageDefinition.Type.fixed,   // 同YAML文件 alatka.parsed.type
        group = "0601",                        // 同YAML文件 alatka.parsed.group
        code = "4118",                         // 同YAML文件 alatka.parsed.code
        kind = MessageDefinition.Kind.request, // 同YAML文件 alatka.parsed.message.request
        remark = "客户以及账户标签内容交易")     // 同YAML文件 alatka.parsed.remark
public class Fixed4118Req extends FixedHeader {

    @FixedFieldMeta(domainNo = 8, length = 8, remark = "标志位")
    private String option;
    @FixedFieldMeta(domainNo = 9, length = 19, remark = "证件号码")
    private String custNbr;
    @FixedFieldMeta(domainNo = 10, length = 19, remark = "卡号")
    private String cardNbr;
    @FixedFieldMeta(domainNo = 11, length = 5, remark = "标签类型")
    private String tagType;
    @FixedFieldMeta(domainNo = 12, length = 4, remark = "标签代码")
    private String tagCode;
    @FixedFieldMeta(domainNo = 13, length = 20, remark = "标签内容")
    private String tagInfo;
    @FixedFieldMeta(domainNo = 14, length = 500, remark = "保留域")
    private String resvd;

    // getter setter...
}
```

##### 1.2.2.响应体定义

```java

@MessageMeta(
        type = MessageDefinition.Type.fixed,   // 同YAML文件 alatka.parsed.type
        group = "0601",                        // 同YAML文件 alatka.parsed.group
        code = "4118",                         // 同YAML文件 alatka.parsed.code
        kind = MessageDefinition.Kind.response, // 同YAML文件 alatka.parsed.message.response
        remark = "客户以及账户标签内容交易")     // 同YAML文件 alatka.parsed.remark
public class Fixed4118Res extends FixedHeader {

    @FixedFieldMeta(domainNo = 8, length = 8, remark = "标志位")
    private String option;
    @FixedFieldMeta(domainNo = 9, length = 19, remark = "证件号码")
    private String custNbr;
    @FixedFieldMeta(domainNo = 10, length = 19, remark = "卡号")
    private String cardNbr;
    @FixedFieldMeta(domainNo = 11, length = 5, remark = "标签类型")
    private String tagType;
    @FixedFieldMeta(domainNo = 12, length = 4, remark = "标签代码")
    private String tagCode;
    @FixedFieldMeta(domainNo = 13, length = 20, remark = "标签内容")
    private String tagInfo;
    @FixedFieldMeta(domainNo = 14, length = 500, remark = "保留域")
    private String resvd;

    // getter setter...
}
```

##### 1.2.3.共用字段定义

```java

// 共用字段可单独定义一个类
public class FixedHeader {

    @FixedFieldMeta(domainNo = 1, length = 4, remark = "交易代码")
    private String trxType;
    @FixedFieldMeta(domainNo = 2, length = 6, remark = "响应码")
    private String retCode;
    @FixedFieldMeta(domainNo = 3, length = 4, remark = "银行代号")
    private String bnkNbr;
    @FixedFieldMeta(domainNo = 5, length = 2, remark = "网点代号")
    private String source;
    @FixedFieldMeta(domainNo = 4, length = 6, remark = "交易来源")
    private String brnNo;
    @FixedFieldMeta(domainNo = 6, length = 6, remark = "操作员号")
    private String opeNo;
    @FixedFieldMeta(domainNo = 7, length = 6, remark = "流水号")
    private Integer seqNo;

    // getter setter...
}
```

#### 1.3.数据库配置

TODO

### 2.报文打包解包

#### 2.1.基于YAML配置方式

```java
import com.alatka.support.parsed.holder.MessageHolder;

public class Test {
    public static void main(String[] args) {
        // 1.加载配置
        String filePath = ""; // 0601.4118.fixed.yml文件classpath
        new FixedYamlMessageDefinitionBuilder().build();

        // 2.接收处理请求报文
        byte[] reqBytes = null; // 需要解包的字节数据
        String reqKey = "fixed:0601:4118:request"; // [type]:[group]:[code]:[kind] 唯一标识一类报文
        MessageHolder req = MessageBuilder.init(reqKey).unpack(reqBytes); // 解包为对应MessageHolder实体

        // 3.业务处理...

        // 4.响应实体序列化为字节数组
        MessageHolder res = null; // 响应实体
        String resKey = "fixed:0601:4118:response"; // [type]:[group]:[code]:[kind] 唯一标识一类报文
        byte[] resBytes = MessageBuilder.init(resKey).pack(res); // 打包响应MessageHolder实体为字节数组

        // 5.响应给客户端...
    }
}
```

#### 2.2.基于注解配置方式

```java
public class Test {
    public static void main(String[] args) {
        // 1.加载配置
        String packagePath = ""; // Fixed4118Req Fixed4118Res FixedHeader 类路径
        new FixedAnnotationMessageDefinitionBuilder(packagePath).build();

        // 2.接收处理请求报文
        byte[] reqBytes = null; // 需要解包的字节数据
        String reqKey = "fixed:0601:4118:request"; // [type]:[group]:[code]:[kind] 唯一标识一类报文
        Fixed4118Req req = MessageBuilder.init(reqKey).unpack(reqBytes); // 解包为对应实体

        // 3.业务处理...

        // 4.响应实体序列化为字节数组
        Fixed4118Res res = null; // 响应实体
        String resKey = "fixed:0601:4118:response"; // [type]:[group]:[code]:[kind] 唯一标识一类报文
        byte[] resBytes = MessageBuilder.init(resKey).pack(res); // 打包响应实体为字节数组

        // 5.响应给客户端...
    }
}
```

## 二、进阶知识

### 子域配置

### 报文

报文由六部分组成唯一标识：**报文类型** **报文分组** **报文代码** **报文种类** **[报文子域]** **[报文子域使用标识]**；其中 **[报文子域]** **[报文子域使用标识]** 非必须存在。

1. **报文类型**：iso（8583）/fixed（固定格式）
2. **报文分组**：机构标识；例如visa、master、cups、jcb、各银行机构等
3. **报文代码**：例如固定格式交易3004（按卡号查询卡资料信息）、4101（自选卡号选择）等
4. **报文种类**：header（报文头）、request（请求报文）、response（应答报文）、payload（报文体）、subPayload（报文子域）
5. **报文子域**：分页子域、8583各类子域等
6. **报文子域使用标识**：8583 ULV/UV类型子域usage值；例如F48域AA/BC/NK，F59域QL/QD/QR 等

## 三、内部原理

###                                                                                                               

## 四、注意事项

- 报文域类型不支持java原始类型（int/byte/long/short/boolean...）：原始类型有默认值，会影响报文域取值和赋值；
-

## 五、TODO

- header处理
- 类/方法范围
- bitmap 长度确定
- pom 优化
- 单元测试
- 字段域
    - 金额字段类型
    - F9 F10汇率字段类型
    - F28交易费类型
    - F35 F36 F45第二磁道 第三磁道 第一磁道类型
    - F57 F59 F60 F61 F104 F113 F116 F117 F121
    - F62 F125 F126
# 固定格式/8583报文解析工具包

## 一、背景介绍

### 1.写在开头

目前市面上的固定格式/8583解析工具存在以下问题：
- 8583不支持子域解析；
- 报文域类型只支持String映射，类型转换需手动进行二次处理；
- 大部分通过java注解方式进行配置，无法做热部署；

该工具包对以上不足进行了优化升级，TODO

### 2.功能概述

- 支持固定格式和8583报文解析，配置方式和解析方式做到统一；
- 支持8583**子域**及其**嵌套子域**解析；
- 支持报文域值类型**映射java类型**（Boolean/Integer/String/LocalDate/BigDecimal/List/Map/POJO...）
- 支持**YAML文件**、**注解**、**数据库表**（待实现）三种配置形式；
- **YAML文件**、**数据库表**支持动态配置，可做热更新；

## 二、快速入门

### 1.maven引入工具包坐标

```xml
<dependency>
  <groupId>com.alatka.support</groupId>
  <artifactId>alatka-parsed</artifactId>
  <version>[latest-version]</version>
</dependency>
```

### 2.报文格式定义配置

以固定格式4118（客户以及账户标签内容交易）报文为例，**YAML配置**、**注解配置**、**数据库配置**三选一。

#### 2.1.YAML配置

##### 2.1.1.YAML文件内容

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

##### 2.1.2.YAML文件名

```text
0601.4118.fixed.yml
```

- **0601**：同`alatka.parsed.group`取值一致
- **4118**：同`alatka.parsed.code`取值一致
- **fixed**：同`alatka.parsed.type`取值一致
- **yml**：文件后缀，指代YAML文件

**注：建议依据以上规则命名YAML文件，方便维护管理，但不强制要求（.fixed.yml后缀除外）。**

#### 2.2.注解配置

##### 2.2.1.请求体定义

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

##### 2.2.2.响应体定义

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

##### 2.2.3.共用字段定义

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

#### 2.3.数据库配置

TODO

### 3.报文打包解包

#### 3.1.基于YAML配置方式

```java
import com.alatka.support.parsed.holder.MessageHolder;

public class Test {
    public static void main(String[] args) {
        // 1.加载配置
        String filePath = ""; // 0601.4118.fixed.yml文件classpath
        new FixedYamlMessageDefinitionBuilder(filePath).build();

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

#### 3.2.基于注解配置方式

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

## 二、基础介绍

### 1.报文格式定义

报文格式定义从**报文类型**和**配置方式**两个维度描述，**报文类型**包括8583和固定格式；**配置方式**包括YAML、注解和数据库；

```yaml
alatka.parsed:
  remark: 信用卡账单明细查询
  type: fixed
  group: "0802"
  code: 3006
  message:
    request:
      - { "domainNo": 1, "name": "trxType", "length": 4, "remark": "交易代码", "clazz": "java.lang.String" }
      - { "domainNo": 2, "name": "retCode", "length": 6, "remark": "响应码", "clazz": "java.lang.String" }
      - { "domainNo": 3, "name": "bnkNbr", "length": 4, "remark": "银行代号", "clazz": "java.lang.String" }
      - { "domainNo": 4, "name": "source", "length": 2, "remark": "交易来源", "clazz": "java.lang.String" }
      - { "domainNo": 5, "name": "brnNo", "length": 6, "remark": "网点代号", "clazz": "java.lang.String" }
      - { "domainNo": 6, "name": "opeNo", "length": 6, "remark": "操作员号", "clazz": "java.lang.String" }
      - { "domainNo": 7, "name": "seqNo", "length": 6, "remark": "流水号", "clazz": "java.lang.Integer" }
      - { "domainNo": 8, "name": "cardNbr", "length": 19, "remark": "卡号", "clazz": "java.lang.String" }
      - { "domainNo": 9, "name": "tranYM", "length": 4, "remark": "账单年月", "clazz": "java.time.YearMonth", "pattern": "yyMM" }
      - { "domainNo": 10, "name": "option", "length": 1, "remark": "币种选项", "clazz": "java.lang.String" }
      - { "domainNo": 11, "name": "rtnInd", "length": 1, "remark": "翻页标志", "clazz": "java.lang.String" }
      - { "domainNo": 12, "name": "valDate", "length": 8, "remark": "入账日期", "clazz": "java.time.LocalDate", "pattern": "yyyyMMdd" }
      - { "domainNo": 13, "name": "purDate", "length": 8, "remark": "记录日期", "clazz": "java.time.LocalDate", "pattern": "yyyyMMdd" }
      - { "domainNo": 14, "name": "purTime", "length": 8, "remark": "消费时间", "clazz": "java.time.LocalTime", "pattern": "HHmmssSS" }
      - { "domainNo": 15, "name": "tranNo", "length": 6, "remark": "交易流水号", "clazz": "java.lang.Integer" }
      - { "domainNo": 16, "name": "pinFlag", "length": 1, "remark": "是否检查密码标志", "clazz": "java.lang.String" }
      - { "domainNo": 17, "name": "pin", "length": 8, "remark": "密码", "clazz": "[B" }
      - { "domainNo": 18, "name": "enqFlag", "length": 1, "remark": "查询条件", "clazz": "java.lang.String" }
      - { "domainNo": 19, "name": "orderFlag", "length": 1, "remark": "显示顺序标志", "clazz": "java.lang.String" }
    response:
      - { "domainNo": 1, "name": "trxType", "length": 4, "remark": "交易代码", "clazz": "java.lang.String" }
      - { "domainNo": 2, "name": "retCode", "length": 6, "remark": "响应码", "clazz": "java.lang.String" }
      - { "domainNo": 3, "name": "bnkNbr", "length": 4, "remark": "银行代号", "clazz": "java.lang.String" }
      - { "domainNo": 4, "name": "source", "length": 2, "remark": "交易来源", "clazz": "java.lang.String" }
      - { "domainNo": 5, "name": "brnNo", "length": 6, "remark": "网点代号", "clazz": "java.lang.String" }
      - { "domainNo": 6, "name": "opeNo", "length": 6, "remark": "操作员号", "clazz": "java.lang.String" }
      - { "domainNo": 7, "name": "seqNo", "length": 6, "remark": "流水号", "clazz": "java.lang.Integer" }
      - { "domainNo": 8, "name": "cardNbr", "length": 19, "remark": "卡号", "clazz": "java.lang.String" }
      - { "domainNo": 9, "name": "tranYM", "length": 4, "remark": "账单年月", "clazz": "java.time.YearMonth", "pattern": "yyMM" }
      - { "domainNo": 10, "name": "option", "length": 1, "remark": "币种选项", "clazz": "java.lang.String" }
      - { "domainNo": 11, "name": "counts", "length": 2, "remark": "本次返回交易条数", "clazz": "java.lang.Integer" }
      - { "domainNo": 12, "name": "rtnInd", "length": 1, "remark": "翻页标志", "clazz": "java.lang.String" }
      - { "domainNo": 13, "name": "elements", "fixed": false, "length": 141, "remark": "集合", "clazz": "java.util.ArrayList", "pageSizeName": "counts", "existSubdomain": true, "subdomainType": "LIST" }
    subPayload:
      F13:
        - { "domainNo": 1, "name": "monthNbr", "length": 3, "remark": "月份序号", "clazz": "java.lang.Integer" }
        - { "domainNo": 2, "name": "valDate", "length": 8, "remark": "入账日期", "clazz": "java.time.LocalDate", "pattern": "yyyyMMdd" }
        - { "domainNo": 3, "name": "purDate", "length": 8, "remark": "记录日期", "clazz": "java.time.LocalDate", "pattern": "yyyyMMdd" }
        - { "domainNo": 4, "name": "purTime", "length": 8, "remark": "消费时间", "clazz": "java.time.LocalTime", "pattern": "HHmmssSS" }
        - { "domainNo": 5, "name": "tranNo", "length": 6, "remark": "交易流水号", "clazz": "java.lang.Integer" }
        - { "domainNo": 6, "name": "tranType", "length": 4, "remark": "交易类型", "clazz": "java.lang.String" }
        - { "domainNo": 7, "name": "amount", "length": 12, "remark": "交易金额", "clazz": "java.math.BigDecimal" }
        - { "domainNo": 8, "name": "amountFl", "length": 1, "remark": "交易金额符号", "clazz": "java.lang.String" }
        - { "domainNo": 9, "name": "authCode", "length": 6, "remark": "授权代码", "clazz": "java.lang.String" }
        - { "domainNo": 10, "name": "desline1", "length": 42, "remark": "交易描述1", "clazz": "java.lang.String" }
        - { "domainNo": 11, "name": "desline2", "length": 25, "remark": "交易描述2", "clazz": "java.lang.String" }
        - { "domainNo": 12, "name": "cardEnd", "length": 4, "remark": "卡号后四位", "clazz": "java.lang.String" }
        - { "domainNo": 13, "name": "currNum", "length": 3, "remark": "货币代码", "clazz": "java.lang.String" }
        - { "domainNo": 14, "name": "mpFlag", "length": 1, "remark": "保留字段1", "clazz": "java.lang.String" }
        - { "domainNo": 15, "name": "purDate1", "length": 4, "remark": "消费日期", "clazz": "java.time.MonthDay", "pattern": "MMdd" }
        - { "domainNo": 16, "name": "revInd", "length": 1, "remark": "撤销冲正标志", "clazz": "java.lang.Integer" }
        - { "domainNo": 17, "name": "mcc", "length": 4, "remark": "商户类别", "clazz": "java.lang.String" }
        - { "domainNo": 18, "name": "facePayFlag", "length": 1, "remark": "人脸支付标志", "clazz": "java.lang.Integer" }
```

- `alatka.parsed`：根节点
- `alatka.parsed.remark`：接口备注
- `alatka.parsed.charset`：报文字符集，默认GB18030
- `alatka.parsed.type`：报文类型，取值为fixed/iso
- `alatka.parsed.group`：
- `alatka.parsed.code`：
- `alatka.parsed.message`：
- `alatka.parsed.message.request`：
- `alatka.parsed.message.response`：
- `alatka.parsed.message.subPayload`：

|    |  8583 | 固定格式 |
|----|-----| ------|
|YAML|IsoYamlMessageDefinitionBuilder|FixedYamlMessageDefinitionBuilder|
|注解|IsoAnnotationMessageDefinitionBuilder|FixedAnnotationMessageDefinitionBuilder|
|数据库|IsoDatabaseMessageDefinitionBuilder|FixedDatabaseMessageDefinitionBuilder|

YAML配置方式

```java
String classpath=""; // YAML配置文件所在classpath
MessageDefinitionBuilder builder = new IsoYamlMessageDefinitionBuilder(classpath);
builder.build();
```

注解配置方式

```java
String packagePath=""; // 注解类所在包路径
MessageDefinitionBuilder builder = new IsoAnnotationMessageDefinitionBuilder(packagePath);
builder.build();
```

数据库配置方式

```java
MessageDefinitionBuilder builder = new IsoDatabaseMessageDefinitionBuilder();
builder.build();
```

### 2.

## 三、进阶知识

### 1.YAML/注解/数据库配置方式使用场景

- YAML文件具有动态加载功能，工具包提供在线刷新方法，可手动触发或与第三方配置中心服务集成，可以做到配置热更新；
  所以YAML方式适合交易转发类应用，TODO
  
- 注解方式

### 子域配置

### 报文

报文由六部分组成唯一标识：**报文类型**/**报文分组**/**报文代码**/**报文种类**/**[报文子域]**/**[报文子域使用标识]**；其中 **[报文子域]**/**[报文子域使用标识]** 非必须存在。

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
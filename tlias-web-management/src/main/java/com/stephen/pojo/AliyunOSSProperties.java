package com.stephen.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/*
* 该实体类对应配置文件的aliyun.oss
* */

@Data
@NoArgsConstructor
@AllArgsConstructor
@Component//交给spring容器管理,成为bean对象了
@ConfigurationProperties(prefix="aliyun.oss")//将配置文件以prefix为前缀的key值对应赋值给类的属性,可以直接访问类的属性值了
//以后想使用配置值,直接注入这个bean,就可以访问对应属性值了
public class AliyunOSSProperties {
    private String endpoint;
    private String bucketName;
    private String region;

}

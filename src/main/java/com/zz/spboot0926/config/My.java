package com.zz.spboot0926.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties("my")
@Data
public class My {
    private String aa;
    private Integer age;
    private String gender;
    private String tel;
}

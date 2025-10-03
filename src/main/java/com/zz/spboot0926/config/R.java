package com.zz.spboot0926.config;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
public class R <T>{
    private T data;
    private String msg;
    private Integer code;
    private Integer count;
}

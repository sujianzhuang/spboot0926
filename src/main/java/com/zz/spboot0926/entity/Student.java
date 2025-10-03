package com.zz.spboot0926.entity;

import java.io.Serializable;
import lombok.Data;

/**
 * student
 */
@Data
public class Student implements Serializable {
    private Integer id;

    private String name;

    private Integer age;

    /**
     * 身份证号
     */
    private String cardno;

    private static final long serialVersionUID = 1L;
}
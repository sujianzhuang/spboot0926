package com.zz.spboot0926.entity;

import java.io.Serializable;
import lombok.Data;

/**
 * card
 */
@Data
public class Card implements Serializable {
    private Integer id;

    /**
     * 身份证号
     */
    private String cardno;

    /**
     * 签发机关
     */
    private String issue;

    /**
     * 有效日期
     */
    private String validdate;

    private static final long serialVersionUID = 1L;
}
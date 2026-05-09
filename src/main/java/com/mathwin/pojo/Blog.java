package com.mathwin.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Blog{
    private Integer id;
    private String title;
    private String content;
    private String views;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date createTime;
    private String description;
    private Type type;
    private Integer typeId;
    private MathWinner mathWinner;
    private String account;
}



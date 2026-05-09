package com.mathwin.pojo;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Data
public class DetailedBlog{
    //博客信息
    private Integer id;
    private String title;
    private Integer views;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date createTime;
    private String content;
    //类型
    private String typeName;
    //用户
    private String username;
    private String headimg;

}

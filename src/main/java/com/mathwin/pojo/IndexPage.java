package com.mathwin.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class IndexPage {
    //博客信息
    private Integer id;
    private String title;
    private Integer views;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date createTime;
    private String description;
    //博客类型
    private String typeName;
    //用户名
    private String username;
    //用户头像
    private String headimg;
}

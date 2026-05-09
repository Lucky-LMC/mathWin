package com.mathwin.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BlogComment {
    private Integer id;
    private String account;
    private String commentContent;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date commentTime;
    private Integer blogId;
    private String username;
    private String headimg;

}

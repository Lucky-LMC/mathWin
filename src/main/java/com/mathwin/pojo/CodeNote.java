package com.mathwin.pojo;


import lombok.Data;

import java.util.Date;

@Data
public class CodeNote {
    private long id;
    private String title;
    private String mdContent;
    private String category;
    private Date publishTime;
}
package com.mathwin.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * @Author:LMC
 * @DATE:2023/12/20
 */

@Data
@AllArgsConstructor
@NoArgsConstructor

public class Video {
    private Integer id;
    private String fileUrl;
    private String name;
    private String label;
    private String intro;
    private String account;
    private Integer views;
    private Date datetime;

    public Video(String fileUrl, String name, String label, String intro, String account, Integer views, Date datetime) {
        this.fileUrl = fileUrl;
        this.name = name;
        this.label = label;
        this.intro = intro;
        this.account = account;
        this.views = views;
        this.datetime = datetime;
    }
}

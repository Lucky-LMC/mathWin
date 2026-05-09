package com.mathwin.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

/**
 * @Author:LMC
 * @DATE:2024/1/2
 */

@Data
@AllArgsConstructor
@NoArgsConstructor
public class VideoComment {
    private Integer id;//评论id
    private Integer videoId;//视频id
    private String content;//评论内容
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date time;//评论时间
    private String username;//用户名
    private String headimg;//头像
    private String account;//账户
    private String username1;//回复人用户名
    private String content1;//回复人的内容
    private String headimg1;//回复人头像
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date time1;//回复时间
    private String account1;//回复人账户



    public VideoComment(Integer videoId, String content, Date time, String username, String headimg, String account, String username1, String content1, String headimg1, Date time1, String account1) {
        this.videoId = videoId;
        this.content = content;
        this.time = time;
        this.username = username;
        this.headimg = headimg;
        this.account = account;
        this.username1 = username1;
        this.content1 = content1;
        this.headimg1 = headimg1;
        this.time1 = time1;
        this.account1 = account1;
    }
}

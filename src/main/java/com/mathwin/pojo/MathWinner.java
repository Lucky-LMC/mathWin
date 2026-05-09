package com.mathwin.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

/**
 * @Author:LMC
 * @DATE:2023/12/23
 */


@Data
@NoArgsConstructor
@AllArgsConstructor
public class MathWinner {

    private String username; // 用户名
    private String account; // 账号
    private String password; // 密码
    private String gender; // 性别
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date registeTime; // 注册时间
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date birthday; // 生日
    private String motto; // 个性签名
    private String headimg;//头像


    public MathWinner(String username, String account, String password, Date registeTime) {
        this.username = username;
        this.account = account;
        this.password = password;
        this.registeTime = registeTime;
    }

    public MathWinner(String username, String account, String gender, Date registeTime, Date birthday, String motto, String headimg) {
        this.username = username;
        this.account = account;
        this.gender = gender;
        this.registeTime = registeTime;
        this.birthday = birthday;
        this.motto = motto;
        this.headimg = headimg;
    }
}

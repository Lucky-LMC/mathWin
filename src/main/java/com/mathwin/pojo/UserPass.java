package com.mathwin.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * program: MathWinVersionOne
 * <p>
 * author: Barry·Allen
 * <p>
 * create: 2023-12-26 20:21
 **/

// 用户通过的所有题目

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserPass {

    private String account;
    private String problemsone;
    private String problemstwo;
    private String problemsthree;
}

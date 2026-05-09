package com.mathwin.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * program: MathWinVersionOne
 * <p>
 * author: Barry·Allen
 * <p>
 * create: 2024-01-01 19:46
 **/

// 用于求用户通过题目的总长度
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LenUserPass {

    private Integer len1;
    private Integer len2;
    private Integer len3;
}

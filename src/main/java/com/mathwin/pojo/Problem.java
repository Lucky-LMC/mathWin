package com.mathwin.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * program: MathWinVersionOne
 * <p>
 * author: Barry·Allen
 * <p>
 * create: 2023-12-26 20:00
 **/

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Problem {

    private Integer id;
    private String label;
    private String chapter;
    private String level;
    private Integer pass;
    private String answer; // 证明题没有答案
    private String content;
    private String parse; // 题目解析
}

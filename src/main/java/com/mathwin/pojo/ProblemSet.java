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

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProblemSet {

    private Integer id;
    private String name;
    private String problemsone;
    private String problemstwo;
    private String problemsthree;
    private String account;
}

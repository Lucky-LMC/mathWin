package com.mathwin.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * program: MathWinVersionOne
 * <p>
 * author: Barry·Allen
 * <p>
 * create: 2024-01-01 20:51
 **/

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProblemParse {

    private Integer parseid;
    private Integer id;
    private String parse;
    private String account;
}

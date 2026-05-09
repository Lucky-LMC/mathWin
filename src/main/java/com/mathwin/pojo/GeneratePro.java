package com.mathwin.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * program: MathWinVersionOne
 * <p>
 * author: Barry·Allen
 * <p>
 * create: 2024-03-11 10:25
 **/

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GeneratePro {

    private Integer id;
    private String name;
    private String problem;
    private String time;
}

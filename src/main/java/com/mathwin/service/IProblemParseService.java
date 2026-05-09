package com.mathwin.service;

import com.mathwin.pojo.ProblemParse;
import org.apache.ibatis.annotations.Param;

/**
 * program: MathWinVersionOne
 * <p>
 * author: Barry·Allen
 * <p>
 * create: 2024-01-02 09:58
 **/

public interface IProblemParseService {

    // 根据题目id和account查询题解
    ProblemParse proParse(Integer id, String account);

    // 根据题目id和account更新题解
    int modifyParse(Integer id, String account, String parse);
}

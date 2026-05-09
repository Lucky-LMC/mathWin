package com.mathwin.dao;

import com.mathwin.pojo.ProblemParse;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * program: MathWinVersionOne
 * <p>
 * author: Barry·Allen
 * <p>
 * create: 2024-01-02 09:58
 **/

@Mapper
public interface IProblemParseDao {

    // 根据题目id和account查询题解
    ProblemParse proParse(@Param("id") Integer id, @Param("account") String account);

    // 根据题目id和account更新题解
    int modifyParse(@Param("id") Integer id, @Param("account") String account, @Param("parse") String parse);

}

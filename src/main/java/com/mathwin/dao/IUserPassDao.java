package com.mathwin.dao;

import com.mathwin.pojo.LenUserPass;
import com.mathwin.pojo.UserPass;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * program: MathWinVersionOne
 * <p>
 * author: Barry·Allen
 * <p>
 * create: 2024-01-01 15:36
 **/

@Mapper
public interface IUserPassDao {

    // 根据account查询题集
    UserPass userPass(String account);

    // 查询所有用户通过题目的总长度
    List<LenUserPass> queryLens();

    // 查询指定用户通过题目的总长度（根据account）
    LenUserPass queryLenByAc(String account);

}

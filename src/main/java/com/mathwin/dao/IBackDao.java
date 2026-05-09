package com.mathwin.dao;

import com.mathwin.pojo.MathWinner;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * program: MathWinVersionOne
 * <p>
 * author: Barry·Allen
 * <p>
 * create: 2024-03-28 11:24
 **/

@Mapper
public interface IBackDao {

    List<Map> countProblemByLabel();

    Map<String,Map> countProblemByChapter();

    // 用户后台管理
    List<MathWinner> backUserList();
    List<MathWinner> backUserListByPage(@Param("page") int page, @Param("pageSize") int pageSize);
    int countBackUserList();

    List<String> queryHallOfFame();

}

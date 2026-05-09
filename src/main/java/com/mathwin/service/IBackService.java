package com.mathwin.service;

import com.mathwin.pojo.MathWinner;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * program: MathWinVersionOne
 * <p>
 * author: Barry·Allen
 * <p>
 * create: 2024-03-28 11:25
 **/

public interface IBackService {

    List<Map> countProblemByLabel();

    Map<String,Map> countProblemByChapter();

    // 用户后台管理
    List<MathWinner> backUserList();
    List<MathWinner> backUserListByPage(int page, int pageSize);
    int countBackUserList();

    List<String> queryHallOfFame();


}

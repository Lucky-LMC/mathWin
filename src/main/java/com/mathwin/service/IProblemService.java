package com.mathwin.service;

import com.mathwin.pojo.Problem;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * program: MathWinVersionOne
 * <p>
 * author: Barry·Allen
 * <p>
 * create: 2023-12-26 20:02
 **/

public interface IProblemService {

    // 查询所有题目（分页 常规方法实现）
    List<Problem> problemList();
    List<Problem> problemListByPage(int page, int pageSize);
    int countProblemList();

    // 根据标签or内容查询题目
    List<Problem> queryProByLabel(String search);
    List<Problem> queryProByLabelPage(String search, int page, int pageSize);
    int countProblemListByLabel(String search);

    // 根据章节查询题目
    List<Problem> queryProByChapter(String chapter);
    List<Problem> queryProByChapterPage(String chapter, int page, int pageSize);
    int countProblemListByChapter(String chapter);

    // 根据多个id查询
    List<Problem> queryProByIds(List<Integer> problemIdList);
    List<Problem> queryProByIdsPage(List<Integer> problemIdList, int page, int pageSize);
    int countqueryProByIds(List<Integer> problemIdList);

    // 根据除去的部分id查询其余的题目
    List<Problem> queryProNotIds(List<Integer> userPassList);
    List<Problem> queryProNotIdsPage(List<Integer> userPassList, int page, int pageSize);
    int countQueryProNotIds(List<Integer> userPassList);

    // 根据题目id查询题目内容content
    String queryContentById(Integer id);

    //根据章节查询
    List<Problem> queryProblemByChapter(List<String> chapter);

}

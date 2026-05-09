package com.mathwin.service;

import com.mathwin.pojo.GeneratePro;
import com.mathwin.pojo.Problem;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * program: MathWinVersionOne
 * <p>
 * author: Barry·Allen
 * <p>
 * create: 2024-03-11 10:29
 **/

public interface IGenerateProService {

    // 查询所有生成题集
    List<GeneratePro> generateProList();

    // 随机生成新的题集
    int addGeneratePro(String name, String problem, String time);

    // 根据生成题集的id查询题目
    String queryGenerateProById(Integer id);

    List<Problem> queryProblemByChapter(List<String> chapter);

    Problem OneQuestion();

    String getAnswerById(Integer id);

}

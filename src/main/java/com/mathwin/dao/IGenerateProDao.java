package com.mathwin.dao;

import com.mathwin.pojo.GeneratePro;
import com.mathwin.pojo.Problem;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * program: MathWinVersionOne
 * <p>
 * author: Barry·Allen
 * <p>
 * create: 2024-03-11 10:28
 **/

@Mapper
public interface IGenerateProDao {

    // 查询所有生成题集
    List<GeneratePro> generateProList();

    // 随机生成新的题集
    int addGeneratePro(@Param("name") String name, @Param("problem") String problem, @Param("time") String time);

    // 根据生成题集的id查询题目
    String queryGenerateProById(@Param("id") Integer id);

    // ----------------------------------
    List<Problem> queryProblemByChapter(@Param("chapter") List<String> chapter);

    Problem OneQuestion();

    String getAnswerById(@Param("id") Integer id);

}

package com.mathwin.dao;

import com.mathwin.pojo.Problem;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * program: MathWinVersionOne
 * <p>
 * author: Barry·Allen
 * <p>
 * create: 2023-12-26 20:06
 **/

@Mapper
public interface IProblemDao {

    // 查询所有题目（分页 常规方法实现）
    List<Problem> problemList();
    List<Problem> problemListByPage(@Param("page") int page,@Param("pageSize") int pageSize);
    int countProblemList();

    // 根据标签or内容查询题目
    List<Problem> queryProByLabel(String search);
    List<Problem> queryProByLabelPage(@Param("search") String search, @Param("page") int page,@Param("pageSize") int pageSize);
    int countProblemListByLabel(String search);

    // 根据章节查询题目
    List<Problem> queryProByChapter(String chapter);
    List<Problem> queryProByChapterPage(@Param("chapter") String chapter, @Param("page") int page,@Param("pageSize") int pageSize);
    int countProblemListByChapter(String chapter);

    // 根据多个id查询题目
    // 注：List即使单独作为参数的时候 also 需要使用@Param注解标识 ！！！
    List<Problem> queryProByIds(@Param("problemIdList") List<Integer> problemIdList);
    List<Problem> queryProByIdsPage(@Param("problemIdList") List<Integer> problemIdList, @Param("page") int page,@Param("pageSize") int pageSize);
    int countqueryProByIds(@Param("problemIdList") List<Integer> problemIdList);

    // 根据除去的部分id查询其余的题目
    List<Problem> queryProNotIds(@Param("userPassList") List<Integer> userPassList);
    List<Problem> queryProNotIdsPage(@Param("userPassList") List<Integer> userPassList, @Param("page") int page,@Param("pageSize") int pageSize);
    int countQueryProNotIds(@Param("userPassList") List<Integer> userPassList);

    // 根据题目id查询题目内容content
    String queryContentById(Integer id);

    //根据章节查询
    List<Problem> queryProblemByChapter(@Param("chapter") List<String> chapter);

}

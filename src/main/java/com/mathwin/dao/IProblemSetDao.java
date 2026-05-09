package com.mathwin.dao;

import com.mathwin.pojo.ProblemSet;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * program: MathWinVersionOne
 * <p>
 * author: Barry·Allen
 * <p>
 * create: 2023-12-30 12:35
 **/

@Mapper
public interface IProblemSetDao {

    // 根据id查询题集
    ProblemSet problemSet(Integer id);

    // 根据accout查询题集
    List<ProblemSet> queryProblemSetByAc(String account);

    // 根据id更新题集（目前只是题集3）
    int modifyProblemSet(@Param("id") Integer id, @Param("problemThreeNew") String problemThreeNew);

    // 新增题集
    int addProblemSet(@Param("name") String name, @Param("problemThree") String problemThree, @Param("account") String account);

}

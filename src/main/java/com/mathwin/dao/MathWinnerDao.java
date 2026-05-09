package com.mathwin.dao;

import com.mathwin.pojo.MathWinner;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Mapper
@Repository
public interface MathWinnerDao {

    int insertMathWinner(@Param("mathWinner") MathWinner mathWinner);

    List<MathWinner> queryMathWinner();

    String queryMathWinnerPasswordByAccount(String account);

    MathWinner queryMathWinnerByAccount(String account);

    int updateMathWinner(@Param("mathWinner") MathWinner mathWinner);
}

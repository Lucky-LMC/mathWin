package com.mathwin.service;

import com.mathwin.pojo.MathWinner;
import org.apache.ibatis.annotations.Param;

import java.util.List;


public interface IMathWinnerService {
    int insertMathWinner(MathWinner mathWinner);

    List<MathWinner> queryMathWinner();

    String queryMathWinnerPasswordByAccount(String account);

    MathWinner queryMathWinnerByAccount(String account);

    int updateMathWinner(MathWinner mathWinner);


}

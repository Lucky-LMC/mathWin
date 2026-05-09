package com.mathwin.service.impl;

import com.mathwin.dao.MathWinnerDao;
import com.mathwin.pojo.MathWinner;
import com.mathwin.service.IMathWinnerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @Author:LMC
 * @DATE:2023/12/23
 */

@Service
public class MathWinnerService implements IMathWinnerService {
    @Autowired
    MathWinnerDao mathWinnerDao;
    @Override
    public int insertMathWinner(MathWinner mathWinner) {

        return mathWinnerDao.insertMathWinner(mathWinner);
    }

    @Override
    public List<MathWinner> queryMathWinner() {
        return mathWinnerDao.queryMathWinner();
    }

    @Override
    public String queryMathWinnerPasswordByAccount(String account) {
        return mathWinnerDao.queryMathWinnerPasswordByAccount(account);
    }

    @Override
    public MathWinner queryMathWinnerByAccount(String account) {
        return mathWinnerDao.queryMathWinnerByAccount(account);
    }

    @Override
    public int updateMathWinner(MathWinner mathWinner) {
        return mathWinnerDao.updateMathWinner(mathWinner);
    }
}

package com.mathwin.service.impl;

import com.mathwin.dao.IProblemSetDao;
import com.mathwin.pojo.ProblemSet;
import com.mathwin.service.IProblemSetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * program: MathWinVersionOne
 * <p>
 * author: Barry·Allen
 * <p>
 * create: 2023-12-30 12:46
 **/

@Service
public class ProblemSetServiceImpl implements IProblemSetService {

    @Autowired
    private IProblemSetDao problemSetDao;

    @Override
    public ProblemSet problemSet(Integer id) {

        return problemSetDao.problemSet(id);
    }

    @Override
    public List<ProblemSet> queryProblemSetByAc(String account) {

        return problemSetDao.queryProblemSetByAc(account);
    }

    @Override
    public int modifyProblemSet(Integer id, String problemThreeNew) {

        return problemSetDao.modifyProblemSet(id, problemThreeNew);
    }

    @Override
    public int addProblemSet(String name, String problemThree, String account) {

        return problemSetDao.addProblemSet(name, problemThree, account);
    }
}

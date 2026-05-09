package com.mathwin.service.impl;

import com.mathwin.dao.IProblemParseDao;
import com.mathwin.pojo.ProblemParse;
import com.mathwin.service.IProblemParseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * program: MathWinVersionOne
 * <p>
 * author: Barry·Allen
 * <p>
 * create: 2024-01-02 09:59
 **/

@Service
public class ProblemParseService implements IProblemParseService {

    @Autowired
    private IProblemParseDao problemParseDao;

    @Override
    public ProblemParse proParse(Integer id, String account) {

        return problemParseDao.proParse(id, account);
    }

    @Override
    public int modifyParse(Integer id, String account, String parse) {

        return problemParseDao.modifyParse(id, account, parse);
    }
}

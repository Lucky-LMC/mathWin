package com.mathwin.service.impl;

import com.mathwin.dao.IGenerateProDao;
import com.mathwin.pojo.GeneratePro;
import com.mathwin.pojo.Problem;
import com.mathwin.service.IGenerateProService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * program: MathWinVersionOne
 * <p>
 * author: Barry·Allen
 * <p>
 * create: 2024-03-11 10:29
 **/

@Service
public class GenerateProServiceImpl implements IGenerateProService {

    @Autowired
    private IGenerateProDao generateProDao;

    @Override
    public List<GeneratePro> generateProList() {

        return generateProDao.generateProList();
    }

    @Override
    public int addGeneratePro(String name, String problem, String time) {

        return generateProDao.addGeneratePro(name, problem, time);
    }

    @Override
    public String queryGenerateProById(Integer id) {

        return generateProDao.queryGenerateProById(id);
    }

    @Override
    public List<Problem> queryProblemByChapter(List<String> chapter) {

        return generateProDao.queryProblemByChapter(chapter);
    }

    @Override
    public Problem OneQuestion() {

        return generateProDao.OneQuestion();
    }

    @Override
    public String getAnswerById(Integer id) {

        return generateProDao.getAnswerById(id);
    }
}

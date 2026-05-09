package com.mathwin.service.impl;

import com.mathwin.dao.IProblemDao;
import com.mathwin.pojo.Problem;
import com.mathwin.service.IProblemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * program: MathWinVersionOne
 * <p>
 * author: Barry·Allen
 * <p>
 * create: 2023-12-26 20:02
 **/

@Service
public class ProblemServiceImpl implements IProblemService {

    @Autowired
    private IProblemDao problemDao;

    @Override
    public List<Problem> problemList() {

        return problemDao.problemList();
    }
    @Override
    public List<Problem> problemListByPage(int page, int pageSize) {
        //SELECT * FROM `book` LIMIT 0,5 //第一个0是表示从第1条开始，第二个5表示查询五条数据
        //修改
        int startPageNum = (page - 1) * pageSize;//0;5;...开始的条数
        return problemDao.problemListByPage(startPageNum, pageSize);
    }
    @Override
    public int countProblemList() {

        return problemDao.countProblemList();
    }

    // --------------------------------------- 分界线
    @Override
    public List<Problem> queryProByLabel(String search) {

        return problemDao.queryProByLabel(search);
    }
    @Override
    public List<Problem> queryProByLabelPage(String search, int page, int pageSize) {

        int startPageNum = (page - 1) * pageSize;//0;5;...开始的条数
        return problemDao.queryProByLabelPage(search, startPageNum, pageSize);
    }
    @Override
    public int countProblemListByLabel(String search) {

        return problemDao.countProblemListByLabel(search);
    }

    // --------------------------------------- 分界线
    @Override
    public List<Problem> queryProByChapter(String chapter) {

        return problemDao.queryProByChapter(chapter);
    }
    @Override
    public List<Problem> queryProByChapterPage(String chapter, int page, int pageSize) {

        int startPageNum = (page - 1) * pageSize;//0;5;...开始的条数
        return problemDao.queryProByChapterPage(chapter, startPageNum, pageSize);
    }
    @Override
    public int countProblemListByChapter(String chapter) {

        return problemDao.countProblemListByChapter(chapter);
    }

    // --------------------------------------- 分界线
    @Override
    public List<Problem> queryProByIds(List<Integer> problemIdList) {

        return problemDao.queryProByIds(problemIdList);
    }
    @Override
    public List<Problem> queryProByIdsPage(List<Integer> problemIdList, int page, int pageSize) {

        int startPageNum = (page - 1) * pageSize;//0;5;...开始的条数
        return problemDao.queryProByIdsPage(problemIdList, startPageNum, pageSize);
    }
    @Override
    public int countqueryProByIds(List<Integer> problemIdList) {

        return problemDao.countqueryProByIds(problemIdList);
    }

    // --------------------------------------- 分界线
    @Override
    public List<Problem> queryProNotIds(List<Integer> userPassList) {

        return problemDao.queryProNotIds(userPassList);
    }
    @Override
    public List<Problem> queryProNotIdsPage(List<Integer> userPassList, int page, int pageSize) {

        int startPageNum = (page - 1) * pageSize;//0;5;...开始的条数
        return problemDao.queryProNotIdsPage(userPassList, startPageNum, pageSize);
    }
    @Override
    public int countQueryProNotIds(List<Integer> userPassList) {

        return problemDao.countQueryProNotIds(userPassList);
    }

    @Override
    public String queryContentById(Integer id) {

        return problemDao.queryContentById(id);
    }

    @Override
    public List<Problem> queryProblemByChapter(List<String> chapter) {
        return problemDao.queryProblemByChapter(chapter);
    }
}

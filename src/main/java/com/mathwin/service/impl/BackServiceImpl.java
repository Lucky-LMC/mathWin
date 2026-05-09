package com.mathwin.service.impl;

import com.mathwin.dao.IBackDao;
import com.mathwin.pojo.MathWinner;
import com.mathwin.service.IBackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * program: MathWinVersionOne
 * <p>
 * author: Barry·Allen
 * <p>
 * create: 2024-03-28 11:25
 **/

@Service
public class BackServiceImpl implements IBackService {

    @Autowired
    private IBackDao backDao;

    @Override
    public List<Map> countProblemByLabel() {

        return backDao.countProblemByLabel();
    }

    @Override
    public Map<String, Map> countProblemByChapter() {

        return backDao.countProblemByChapter();
    }

    @Override
    public List<MathWinner> backUserList() {

        return backDao.backUserList();
    }

    @Override
    public List<MathWinner> backUserListByPage(int page, int pageSize) {

        //SELECT * FROM `book` LIMIT 0,5 //第一个0是表示从第1条开始，第二个5表示查询五条数据
        //修改
        int startPageNum = (page - 1) * pageSize;//0;5;...开始的条数
        return backDao.backUserListByPage(startPageNum, pageSize);
    }

    @Override
    public int countBackUserList() {

        return backDao.countBackUserList();
    }

    @Override
    public List<String> queryHallOfFame() {

        return backDao.queryHallOfFame();
    }
}

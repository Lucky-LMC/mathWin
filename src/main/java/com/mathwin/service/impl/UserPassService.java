package com.mathwin.service.impl;

import com.mathwin.dao.IUserPassDao;
import com.mathwin.pojo.LenUserPass;
import com.mathwin.pojo.UserPass;
import com.mathwin.service.IUserPassService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * program: MathWinVersionOne
 * <p>
 * author: Barry·Allen
 * <p>
 * create: 2024-01-01 15:38
 **/

@Service
public class UserPassService implements IUserPassService {

    @Autowired
    private IUserPassDao userPassDao;

    @Override
    public UserPass userPass(String account) {

        return userPassDao.userPass(account);
    }

    @Override
    public List<LenUserPass> queryLens() {

        return userPassDao.queryLens();
    }

    @Override
    public LenUserPass queryLenByAc(String account) {

        return userPassDao.queryLenByAc(account);
    }
}

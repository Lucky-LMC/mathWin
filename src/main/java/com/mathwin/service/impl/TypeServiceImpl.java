package com.mathwin.service.impl;

import com.mathwin.dao.TypeDao;
import com.mathwin.pojo.Type;
import com.mathwin.service.TypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class TypeServiceImpl implements TypeService {
    @Autowired
    private TypeDao typedao;

    //首页查询所有类型
    @Override
    public List<Type> getAllTypes() {
        return typedao.getAllTypes();
    }

    //博客新增根据id查询类型展示所有类型信息
    @Override
    public Type getType(Integer id) {
        return typedao.getType(id);
    }
}

package com.mathwin.service;

import com.mathwin.pojo.Type;

import java.util.List;

public interface TypeService {
    //首页查询所有类型
    List<Type> getAllTypes();

    //博客新增根据id查询类型展示所有类型信息
    Type getType(Integer id);
}

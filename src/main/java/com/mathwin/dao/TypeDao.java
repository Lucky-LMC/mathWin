package com.mathwin.dao;

import com.mathwin.pojo.Type;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

import java.util.List;
@Mapper
@Repository
public interface TypeDao {
    //首页查询所有类型
    List<Type> getAllTypes();

    //博客新增根据id查询类型展示所有类型信息
    Type getType(Integer id);

    //新增保存类型
    int saveType(Type type);
}

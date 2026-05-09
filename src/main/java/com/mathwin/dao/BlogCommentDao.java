package com.mathwin.dao;

import com.mathwin.pojo.BlogComment;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

import java.util.List;
@Mapper
@Repository
public interface BlogCommentDao {
    //查询博客对应的评论
    List<BlogComment> blogComments(Integer blogID);

    // 添加一个评论
    int saveComment(BlogComment comment);



}

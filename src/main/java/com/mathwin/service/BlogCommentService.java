package com.mathwin.service;

import com.mathwin.pojo.BlogComment;

import java.util.List;

public interface BlogCommentService {
    //查询博客对应的评论信息
    List<BlogComment> blogComments(Integer blogID);

    //添加保存评论
    int saveComment(BlogComment comment);



}

package com.mathwin.service.impl;

import com.mathwin.dao.BlogCommentDao;
import com.mathwin.pojo.BlogComment;
import com.mathwin.service.BlogCommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class BlogCommentServiceImpl implements BlogCommentService {
    @Autowired
    private BlogCommentDao commentdao;

    @Override
    public List<BlogComment> blogComments(Integer blogID) {
        return commentdao.blogComments(blogID);
    }

    //新增评论
    @Override
    public int saveComment(BlogComment comment){
        int rel = commentdao.saveComment(comment);
        return rel;
    }

}

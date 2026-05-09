package com.mathwin.controller;

import com.mathwin.pojo.BlogComment;
import com.mathwin.pojo.MathWinner;
import com.mathwin.service.BlogCommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.servlet.http.HttpSession;
import java.util.Date;

@Controller
public class BlogCommentController {

    @Autowired
    private BlogCommentService commentservice;

    //新增评论
    @GetMapping("/comments")
    public String comment(HttpSession session, @RequestParam String content,@RequestParam String account) {
        MathWinner mathwinner = (MathWinner) session.getAttribute("mathWinner");
        Integer blogid = (Integer) session.getAttribute("blogid");

        BlogComment blogComment = new BlogComment();
        blogComment.setCommentContent(content);
        blogComment.setAccount(account);
        blogComment.setBlogId(blogid);
        blogComment.setHeadimg(mathwinner.getHeadimg());
        blogComment.setCommentTime(new Date());
        commentservice.saveComment(blogComment);
        return "forward:/blog/"+blogid;
    }
}
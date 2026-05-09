package com.mathwin.controller;

import com.mathwin.pojo.Blog;
import com.mathwin.service.BlogService;
import com.mathwin.service.TypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.servlet.http.HttpSession;

@Controller
public class BlogAddController {
    @Autowired
    private BlogService blogservice;
    @Autowired
    private TypeService typeservice;

    @PostMapping("/blogadd")
    public String post(Blog blog, RedirectAttributes attributes, HttpSession session, @RequestParam("md-content-markdown-doc") String content){
        //新增的时候需要传递blog对象，blog对象需要有mathwinner
        blog.setAccount((String) session.getAttribute("account"));
        //设置blog的type
        blog.setType(typeservice.getType(blog.getTypeId()));
        //设置用户Account
        blog.setContent(content);

        int rel = blogservice.saveBlog(blog);
        if(rel == 0){
            attributes.addFlashAttribute("message", "新增失败");
        }else {
            attributes.addFlashAttribute("message", "新增成功");
        }
        return "blogAdd";
    }


}

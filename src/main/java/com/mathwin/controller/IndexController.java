package com.mathwin.controller;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.mathwin.pojo.*;
import com.mathwin.service.BlogCommentService;
import com.mathwin.service.BlogService;
import com.mathwin.service.TypeService;
import com.mathwin.tool.MarkdownUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.List;

@Controller
public class IndexController {

    @Autowired
    private BlogService blogservice;
    @Autowired
    private TypeService typeservice;
    @Autowired
    private BlogCommentService commentservice;

    //首页展示
    @GetMapping("/")
    public String indexNew(Model model){
        //查询最近博客列表
        List<IndexPage> FiveBlogs= blogservice.getNewFiveBlogs();
        model.addAttribute("FiveBlogs",FiveBlogs);
        return "index_new";
    }


    @RequestMapping("/bk")
    public String index(Model model,HttpSession session, @RequestParam(defaultValue = "1",value = "pageNum") Integer pageNum){
        PageHelper.startPage(pageNum,4);
        //查询博客列表
        List<IndexPage> allMessages= blogservice.getAllBlogs();

        //查询类型列表
        List<Type> allTypes = typeservice.getAllTypes();
        //获取博客总数
        Integer totalBlogs = blogservice.getBlogTotalCounts();

        PageInfo<IndexPage> blogPageInfo = new PageInfo<>(allMessages);
        PageInfo<Type> typePageInfo = new PageInfo<>(allTypes);
        model.addAttribute("blogPageInfo",blogPageInfo);
        model.addAttribute("typePageInfo",typePageInfo);
//        model.addAttribute("totalBLogs",totalBlogs);
        session.setAttribute("totalBLogs",totalBlogs);
        return "index";
    }

    //点击标签进行查询对应博客
    @GetMapping("/queryBlogByTypeName/{typename}")
    public String queryBlogByTypeName(Model model, @RequestParam(defaultValue = "1",value = "PageNum") Integer queryPageNum,@PathVariable String typename) {
        PageHelper.startPage(queryPageNum,4);
        //查询博客列表
        List<IndexPage> typeBlogs = blogservice.queryBlogByType(typename);
        //查询类型列表
        List<Type> allTypes = typeservice.getAllTypes();

        PageInfo<IndexPage> PageInfo = new PageInfo<>(typeBlogs);
        PageInfo<Type> typePageInfo = new PageInfo<>(allTypes);

        model.addAttribute("blogPageInfo",PageInfo);
        model.addAttribute("typePageInfo",typePageInfo);
        return "index";
    }


    //全局搜索获取session中的参数
    @PostMapping("/query")
    public String getBlogByTitle(String query,HttpSession httpSession) {
        httpSession.setAttribute("query",query);
        return "forward:/getBlogByTitleOrType";
    }

    //全局搜索查询对应博客
    @PostMapping("/getBlogByTitleOrType")
    public String getBlogByTitle(HttpSession session,Model model, @RequestParam(defaultValue = "1",value = "PageNum") Integer PageNum) {
        String query = (String) session.getAttribute("query");
        PageHelper.startPage(PageNum,4);
        //查询博客列表
        List<IndexPage> typeBlogs = blogservice.getBlogByTitleOrType(query);
        //查询类型列表
        List<Type> allTypes = typeservice.getAllTypes();

        PageInfo<IndexPage> PageInfo = new PageInfo<>(typeBlogs);
        PageInfo<Type> typePageInfo = new PageInfo<>(allTypes);
        model.addAttribute("blogPageInfo",PageInfo);
        model.addAttribute("typePageInfo",typePageInfo);
        return "index";
    }


    //跳转博客新增页面
    @GetMapping("/goBlogAdd")
    public String addNewBlog(Model model,HttpSession session) {
        String account = (String) session.getAttribute("account");
        if (account!=null){
            model.addAttribute("type",typeservice.getAllTypes());
            model.addAttribute("blog", new Blog());
            return "blogAdd";
        }
        return "/login";
    }

    //跳转博客详情页面
    @GetMapping("/blog/{id}")
    public String blog(@PathVariable("id") Integer id, Model model, HttpSession session) {
        DetailedBlog detailedBlog = blogservice.getDetailedBlog(id);
        detailedBlog.setContent(MarkdownUtils.markdownToHtml(detailedBlog.getContent()));
        List<BlogComment> blogComments = commentservice.blogComments(id);
        blogservice.getBlogViewsTotal(id);

        model.addAttribute("detailedBlog", detailedBlog);
        model.addAttribute("blogComments",blogComments);

        session.setAttribute("blogid",id);
        return "blog";
    }


}

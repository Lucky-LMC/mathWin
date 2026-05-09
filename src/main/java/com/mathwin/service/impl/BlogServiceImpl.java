package com.mathwin.service.impl;

import com.mathwin.dao.BlogDao;
import com.mathwin.pojo.Blog;
import com.mathwin.pojo.DetailedBlog;
import com.mathwin.pojo.IndexPage;
import com.mathwin.service.BlogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class BlogServiceImpl implements BlogService {
   @Autowired
   private BlogDao blogdao;
    //分页

    //保存新增博客
    @Override
    public int saveBlog(Blog blog) {
        blog.setCreateTime(new Date());
        blog.setViews("100");
        System.out.println(blog.getViews());
        return blogdao.saveBlog(blog);
    }

    //查询首页全部博客列表信息
    @Override
    public List<IndexPage> getAllBlogs() {
        return blogdao.getAllBlogs();
    }

    //点击标签来查询博客
    @Override
    public List<IndexPage> queryBlogByType(String type) {
        return blogdao.queryBlogByType(type);
    }


    //首页博客全局搜索栏
    @Override
    public List<IndexPage> getBlogByTitleOrType(String query) {

        return blogdao.getBlogByTitleOrType(query);
    }

    //查询博客详情
    @Override
    public DetailedBlog getDetailedBlog(Integer id) {
        return blogdao.getDetailedBlog(id);
    }
    //统计博客浏览次数
    @Override
    public Integer getBlogViewsTotal(Integer blogId) {
        return blogdao.getBlogViewsTotal(blogId);
    }
    //统计博客总数
    @Override
    public Integer getBlogTotalCounts() {
        return blogdao.getBlogTotalCounts();
    }
    //查询我的博客
    @Override
    public List<IndexPage> getAllMyBlogs(String account) {
        return blogdao.getAllMyBlogs(account);
    }

    @Override
    public List<IndexPage> getNewFiveBlogs() {
        return blogdao.getNewFiveBlogs();
    }


}

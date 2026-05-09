package com.mathwin.service;

import com.mathwin.pojo.Blog;
import com.mathwin.pojo.DetailedBlog;
import com.mathwin.pojo.IndexPage;

import java.util.List;

public interface BlogService {
    //点击标签来查询博客
    List<IndexPage> queryBlogByType(String typename);

    //保存新增博客
    int saveBlog(Blog blog);


    //查询首页全部博客信息
    List<IndexPage> getAllBlogs();

    //全局搜索博客列表
    List<IndexPage> getBlogByTitleOrType(String query);

    //查看博客详情
    DetailedBlog getDetailedBlog(Integer id);
    //统计浏览次数
    Integer  getBlogViewsTotal(Integer blogId);

    //统计博客总数
    Integer getBlogTotalCounts();

    //展示个人全部博客
    List<IndexPage> getAllMyBlogs(String account);

    //查询首页最近博客信息(5条)
    List<IndexPage> getNewFiveBlogs();
}

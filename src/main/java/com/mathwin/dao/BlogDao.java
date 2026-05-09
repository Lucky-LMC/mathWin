package com.mathwin.dao;

import com.mathwin.pojo.Blog;
import com.mathwin.pojo.DetailedBlog;
import com.mathwin.pojo.IndexPage;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

import java.util.List;
@Mapper
@Repository
public interface BlogDao {
    //保存新增博客
    int saveBlog(Blog blog);

    //查询首页全部博客信息
    List<IndexPage> getAllBlogs();

   //点击标签来查询博客
     List<IndexPage> queryBlogByType(String typename);

    //通过标题或者类型搜索博客
    List<IndexPage> getBlogByTitleOrType(String query);

    //查看博客详情
    DetailedBlog getDetailedBlog(Integer id);

    //统计博客浏览总数
      Integer  getBlogViewsTotal(Integer blogId);

    //统计博客总数
    Integer  getBlogTotalCounts();
    //个人博客展示
    List<IndexPage> getAllMyBlogs(String account);
    //查询首页最近博客信息(5条)
    List<IndexPage> getNewFiveBlogs();
}

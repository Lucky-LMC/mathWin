package com.mathwin.dao;

import com.mathwin.pojo.VideoComment;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Mapper
@Repository
public interface VideoCommentDao {
    List<VideoComment> queryVideoCommentByVideoId(Integer videoId);

    int insertVideoComment(@Param("videoComment") VideoComment videoComment);

    int updateVideoComment(@Param("username1") String username1,
                           @Param("content1") String content1,
                           @Param("headimg1") String headimg1,
                           @Param("id") Integer id);

    int updateMathWinner(@Param("videoComment")VideoComment videoComment);
    int updateMathWinner1(@Param("videoComment")VideoComment videoComment);
}

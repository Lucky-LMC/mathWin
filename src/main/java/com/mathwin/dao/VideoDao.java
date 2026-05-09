package com.mathwin.dao;

import com.mathwin.pojo.Video;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Mapper
@Repository
public interface VideoDao{

    int insertMp4(@Param("video") Video video);

    List<Video> videoList();

    Video queryVideoById(Integer id);

    List<Video> loadMoreVideos(@Param("start") int start, @Param("pageSize") int pageSize);

    List<Video> queryVideoByLabel(@Param("label") String label,@Param("start") int start, @Param("pageSize") int pageSize);

    List<Video> queryVideosByName(@Param("name") String name,@Param("start") int start, @Param("pageSize") int pageSize);

    int updateVideoViewsByViews(Integer id);

    List<Video> queryVideoByviews();
    
    List<Video> queryVideoByDatetime();

    List<Video> queryVideoByAccount(@Param("account") String account,@Param("start") int start, @Param("pageSize") int pageSize);

}

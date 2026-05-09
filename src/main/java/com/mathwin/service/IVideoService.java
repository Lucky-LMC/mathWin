package com.mathwin.service;



import com.mathwin.pojo.Video;

import org.apache.ibatis.annotations.Param;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;


public interface IVideoService {

    int insertMp4(Video video, MultipartFile file);

    List<Video> videoList();

    Video queryVideById(Integer id);

    List<Video> loadMoreVideos(int page);

    List<Video> queryVideoByLabel(String label,int page);

    List<Video> queryVideosByName(String name,int start);

    int updateVideoViewsByViews(Integer id);

    List<Video> queryVideoByviews();

    List<Video> queryVideoByDatetime();

    List<Video> queryVideoByAccount(String account,int page);

}

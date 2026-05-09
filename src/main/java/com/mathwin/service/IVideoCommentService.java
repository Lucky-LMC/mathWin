package com.mathwin.service;

import com.mathwin.pojo.VideoComment;
import org.apache.ibatis.annotations.Param;

import javax.servlet.http.HttpSession;
import java.util.List;

public interface IVideoCommentService {
    List<VideoComment> queryVideoCommentByVideoId(Integer videoId);

    int insertVideoComment(VideoComment videoComment);

    int updateVideoComment(String username1, String content1, String headimg1, Integer id);
    int updateMathWinner(VideoComment videoComment, HttpSession session);
    int updateMathWinner1(VideoComment videoComment,HttpSession session);


}

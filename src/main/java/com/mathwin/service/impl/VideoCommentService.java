package com.mathwin.service.impl;

import com.mathwin.dao.VideoCommentDao;
import com.mathwin.pojo.MathWinner;
import com.mathwin.pojo.VideoComment;
import com.mathwin.service.IVideoCommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpSession;
import java.util.List;

/**
 * @Author:LMC
 * @DATE:2024/1/2
 */

@Service
public class VideoCommentService implements IVideoCommentService {

    @Autowired
    VideoCommentDao videoCommentDao;

    @Override
    public List<VideoComment> queryVideoCommentByVideoId(Integer videoId) {
        return videoCommentDao.queryVideoCommentByVideoId(videoId);
    }

    @Override
    public int insertVideoComment(VideoComment videoComment) {
        return videoCommentDao.insertVideoComment(videoComment);
    }

    @Override
    public int updateVideoComment(String username1, String content1, String headimg1, Integer id) {
        return videoCommentDao.updateVideoComment(username1,content1,headimg1,id);
    }

    @Override
    public int updateMathWinner(VideoComment videoComment, HttpSession session) {
        MathWinner mathWinner = (MathWinner) session.getAttribute("mathWinner");
        videoComment.setAccount(mathWinner.getAccount());
        videoComment.setUsername(mathWinner.getUsername());
        videoComment.setHeadimg(mathWinner.getHeadimg());
        return videoCommentDao.updateMathWinner(videoComment);
    }

    @Override
    public int updateMathWinner1(VideoComment videoComment,HttpSession session) {
        MathWinner mathWinner = (MathWinner) session.getAttribute("mathWinner");
        videoComment.setAccount1(mathWinner.getAccount());
        videoComment.setUsername1(mathWinner.getUsername());
        videoComment.setHeadimg1(mathWinner.getHeadimg());
        return videoCommentDao.updateMathWinner1(videoComment);
    }
}

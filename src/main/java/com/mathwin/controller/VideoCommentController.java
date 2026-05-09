package com.mathwin.controller;

import com.mathwin.pojo.MathWinner;
import com.mathwin.pojo.VideoComment;
import com.mathwin.service.impl.MathWinnerService;
import com.mathwin.service.impl.VideoCommentService;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpSession;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

/**
 * @Author:LMC
 * @DATE:2024/1/2
 */

@Controller
public class VideoCommentController {
    @Autowired
    VideoCommentService videoCommentService;

    @Autowired
    MathWinnerService mathWinnerService;



    @RequestMapping("/comment/{videoId}/{content}")
    public String comment(@PathVariable Integer videoId, @PathVariable String content, HttpSession session){

        String account = (String) session.getAttribute("account");
        if (account==null){
            return "/login";
        }

        MathWinner mathWinner = mathWinnerService.queryMathWinnerByAccount(account);
        // 获取当前时间
        LocalDateTime currentTime = LocalDateTime.now();
        // 将LocalDateTime转换为Date
        Date registeTime = Date.from(currentTime.atZone(ZoneId.systemDefault()).toInstant());

        VideoComment videoComment = new VideoComment(videoId,content,registeTime,mathWinner.getUsername(),
                                                    mathWinner.getHeadimg(),account,null,null,null,null,null);

        videoCommentService.insertVideoComment(videoComment);

        return "forward:/demo1/"+videoId;
    }

    @RequestMapping("/comment1/{content1}/{videoId}/{account}/{content}")
    public String comment1(@PathVariable String content1, @PathVariable Integer videoId,
                           @PathVariable String account, @PathVariable String content,
                           HttpSession session){

        String account1 = (String) session.getAttribute("account");
        if (account==null){
            return "/login";
        }

        // 获取当前时间
        LocalDateTime currentTime = LocalDateTime.now();
        // 将LocalDateTime转换为Date
        Date registeTime = Date.from(currentTime.atZone(ZoneId.systemDefault()).toInstant());
        MathWinner mathWinner = mathWinnerService.queryMathWinnerByAccount(account);
        MathWinner mathWinner1 = mathWinnerService.queryMathWinnerByAccount(account1);
        VideoComment videoComment = new VideoComment(videoId,
                content,null,mathWinner.getUsername(),mathWinner.getHeadimg(),account,
                mathWinner1.getUsername(),content1,mathWinner1.getHeadimg(),registeTime,account1);


        videoCommentService.insertVideoComment(videoComment);
        return "forward:/demo1/"+videoId;
    }
}

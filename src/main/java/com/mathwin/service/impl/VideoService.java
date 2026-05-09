package com.mathwin.service.impl;

import com.mathwin.dao.VideoDao;
import com.mathwin.pojo.Video;
import com.mathwin.service.IVideoService;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;


import java.io.File;
import java.io.IOException;
import java.util.List;

/**
 * @Author:LMC
 * @DATE:2023/12/20
 */

@Service
public class VideoService implements IVideoService {

    @Autowired
    VideoDao videoDao;


    @Override
    public int insertMp4(Video video, MultipartFile file) {
        // 保存文件到指定目录
        File targetFile = new File("D:\\JAVA\\project\\mathWin\\src\\main\\resources\\static\\video\\", file.getOriginalFilename());
        try {
            file.transferTo(targetFile);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        String fileName = file.getOriginalFilename();// 获取文件名

        if (fileName != null && fileName.length() > 4) {
            fileName = fileName.substring(0, fileName.length() - 4);
        }

        video.setName(fileName);
        video.setFileUrl("\\video"+"\\"+fileName);
        System.out.println(video);


        return videoDao.insertMp4(video);
    }
    @Override
    public List<Video> videoList() {
        return videoDao.videoList();
    }

    @Override
    public Video queryVideById(Integer id) {
        return videoDao.queryVideoById(id);
    }

    @Override
    public List<Video> loadMoreVideos(int page) {
        int pageSize = 8;
        int start = (page - 1) * pageSize;
        return videoDao.loadMoreVideos(start, pageSize);
    }

    @Override
    public List<Video> queryVideoByLabel(String label,int page) {
        int pageSize = 8;
        int start = (page - 1) * pageSize;
        return videoDao.queryVideoByLabel(label,start,pageSize);
    }

    @Override
    public List<Video> queryVideosByName(String name, int page) {
        int pageSize = 8;
        int start = (page - 1) * pageSize;
        return videoDao.queryVideosByName(name,start,pageSize);
    }

    @Override
    public int updateVideoViewsByViews(Integer id) {
        return videoDao.updateVideoViewsByViews(id);
    }

    @Override
    public List<Video> queryVideoByviews() {
        return videoDao.queryVideoByviews();
    }

    @Override
    public List<Video> queryVideoByDatetime() {
        return videoDao.queryVideoByDatetime();
    }

    @Override
    public List<Video> queryVideoByAccount(String account,int page) {
        int pageSize = 8;
        int start = (page - 1) * pageSize;
        return videoDao.queryVideoByAccount(account,start,pageSize);
    }


}

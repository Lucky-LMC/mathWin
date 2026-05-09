package com.mathwin.controller;



import com.mathwin.pojo.MathWinner;
import com.mathwin.pojo.Video;
import com.mathwin.pojo.VideoComment;
import com.mathwin.service.impl.MathWinnerService;
import com.mathwin.service.impl.VideoCommentService;
import com.mathwin.service.impl.VideoService;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpSession;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.*;


/**
 * @Author:LMC
 * @DATE:2023/12/20
 */
@Controller
public class VideoController {

    @Autowired
    VideoService videoService;

    @Autowired
    MathWinnerService mathWinnerService;

    @Autowired
    VideoCommentService videoCommentService;

    /**
     * 跳转video展示页面
     * @return
     */
    @RequestMapping("/video")
    public ModelAndView videoList(){
        ModelAndView modelAndView = new ModelAndView("video");
        return modelAndView;
    }

    /**
     * 跳转上传视频页面
     * @return
     */
    @RequestMapping("/publish")
    public String publish(HttpSession httpSession){
        String account = (String) httpSession.getAttribute("account");
        if (account!=null) return "publish";
        return "/login";
    }



    /**
     * 流加载
     * @param page
     * @return
     */
    @GetMapping("/loadMoreVideos")
    @ResponseBody
    public List<Video> loadMoreVideos(@RequestParam("page") int page,HttpSession session) {
        List<Video> videos = videoService.loadMoreVideos(page);
        System.out.println(videos);
        return videos;
    }

    /**
     * 添加视频
     * @param file
     * @param label
     * @param intro
     * @param account
     * @return
     */
    @PostMapping("/insertMp4")
    public String insertMp4(@RequestParam("file") MultipartFile file, String label, String intro, String account, Model model) {
        // 获取当前时间
        LocalDateTime currentTime = LocalDateTime.now();
        // 将LocalDateTime转换为Date
        Date registeTime = Date.from(currentTime.atZone(ZoneId.systemDefault()).toInstant());

        Video video = new Video();
        video.setLabel(label);
        video.setIntro(intro);
        video.setAccount(account);
        video.setViews(0);
        video.setDatetime(registeTime);
        videoService.insertMp4(video,file);//执行业务逻辑
        model.addAttribute("msg","上传成功！");
        return "forward:/publish";
    }

    /**
     * 播放视频页面
     * @param id
     * @return
     */
    @RequestMapping("/demo/{id}")
    public ModelAndView videoDemo(@PathVariable("id") Integer id
                                    ,HttpSession session,Model model){
        videoService.updateVideoViewsByViews(id);
        List<VideoComment> videoComments = videoCommentService.queryVideoCommentByVideoId(id);
        model.addAttribute("videoComments",videoComments);

        ModelAndView modelAndView = new ModelAndView("video-demo");

        Video video = videoService.queryVideById(id);
        model.addAttribute("video",video);
        String account = video.getAccount();
        MathWinner mathWinner = mathWinnerService.queryMathWinnerByAccount(account);
        model.addAttribute("mathWinner",mathWinner);
        return modelAndView;
    }

    /**
     * 发送评论，并展示
     * @param id
     * @param session
     * @param model
     * @return
     */
    @RequestMapping("/demo1/{id}")
    public ModelAndView videoDemo1(@PathVariable("id") Integer id
            ,HttpSession session,Model model){

        List<VideoComment> videoComments = videoCommentService.queryVideoCommentByVideoId(id);
        model.addAttribute("videoComments",videoComments);

        ModelAndView modelAndView = new ModelAndView("video-demo");

        Video video = videoService.queryVideById(id);
        model.addAttribute("video",video);
        String account = video.getAccount();
        MathWinner mathWinner = mathWinnerService.queryMathWinnerByAccount(account);
        model.addAttribute("mathWinner",mathWinner);
        return modelAndView;
    }

    /**
     * 跳转到根据name查询的video
     * @return
     */
   @PostMapping("/name")
   public String videoName(@RequestParam("name") String name, HttpSession session){
       session.setAttribute("name", name);
       return "video-name";
   }

    /**
     * 根据name查询并实现流加载
     * @param page
     * @param session
     * @return
     */
    @GetMapping("/video-name")
    @ResponseBody
    public List<Video> queryVideosByName(@RequestParam("page") int page,HttpSession session) {
        String name = (String) session.getAttribute("name");
        return videoService.queryVideosByName(name,page);
    }


    /**
     * 跳转到根据label查询的video
     * @return
     */
    @GetMapping("/label/{label}")
    public String videoLabel(@PathVariable("label") String label, HttpSession session){
        session.setAttribute("label", label);
        return "video-label";
    }

    /**
     * 根据label查询并实现流加载
     * @param page
     * @param session
     * @return
     */
    @GetMapping("/video-label")
    @ResponseBody
    public List<Video> queryVideosByLabel(@RequestParam("page") int page,HttpSession session) {
        String label = (String) session.getAttribute("label");

        return videoService.queryVideoByLabel(label,page);
    }

    /**
     * 跳转video-generate
     * @param generate
     * @param session
     * @return
     */
    @GetMapping("/generate/{generate}")
    public String videoGemrate(@PathVariable("generate") String generate, HttpSession session,Model model){
        session.setAttribute("generate", generate);
        model.addAttribute("generate",generate);
        return "video-generate";
    }

    @GetMapping("/video_generate")
    @ResponseBody
    public List<Video> queryVideosGemrate(@RequestParam("page") int page,HttpSession session) {
        String generate = (String) session.getAttribute("generate");
        System.out.println(generate);
        return videoService.queryVideoByLabel(generate,page);
    }

    @RequestMapping("/batch")
    @ResponseBody
    public List<String> videoBatch(){
        List<String> batchs = new ArrayList<>(Arrays.asList(
                "函数极限",
                "一元函数",
                "向量代数",
                "解析几何",
                "多元函数",
                "无穷级数",
                "线性方程",
                "特征向量",
                "随机事件",
                "概率分布",
                "随机变量",
                "数字特征",
                "大数定律",
                "中心极限",
                "数理统计",
                "参数估计",
                "假设检验"
        ));
        Random random = new Random();
        List<String> batch = new ArrayList<>();
        Set<Integer> generatedNumbers = new HashSet<>();
        for (int i=0;i<6;i++){
            int randomNumber;
            do {
                randomNumber = random.nextInt(17);
            } while (generatedNumbers.contains(randomNumber));
            generatedNumbers.add(randomNumber);
            batch.add(batchs.get(randomNumber));
        }
        return batch;
    }


}

package com.mathwin.controller;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.mathwin.pojo.*;
import com.mathwin.service.BlogService;
import com.mathwin.service.TypeService;
import com.mathwin.service.impl.MathWinnerService;

import com.mathwin.service.impl.VideoCommentService;
import com.mathwin.service.impl.VideoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;
import java.util.Objects;

/**
 * @Author:LMC
 * @DATE:2023/12/23
 */

@Controller
public class MathWinnerController {
    @Autowired
    MathWinnerService mathWinnerService;

    @Autowired
    private BlogService blogservice;
    @Autowired
    private TypeService typeservice;

    @Autowired
    VideoService videoService;

    @Autowired
    private VideoCommentService videoCommentService;

    /**
     * 注册
     * @param username
     * @param account
     * @param password
     * @return
     */
    @PostMapping("/register")
    public String register(String username, String account,String password,Model model){


        // 获取当前时间
        LocalDateTime currentTime = LocalDateTime.now();
        // 将LocalDateTime转换为Date
        Date registeTime = Date.from(currentTime.atZone(ZoneId.systemDefault()).toInstant());

        String password1 = mathWinnerService.queryMathWinnerPasswordByAccount(account);
        if (password1==null)
        {
            MathWinner mathWinner = new MathWinner(username,account,password,registeTime);
            mathWinnerService.insertMathWinner(mathWinner);
            model.addAttribute("msg","注册成功！");
            return "login";
        }
        model.addAttribute("msg","账号已存在，请重新输入！");
            return "register";
    }

    /**
     * 进入注册界面
     * @return
     */
    @RequestMapping("/toregister")
    public String toregister(){
        return "register";
    }


    /**
     * 跳转到登录
     * @return
     */
    @RequestMapping("/tologin")
    public String login(){
        return "login";
    }

    /**
     * 登录
     * @param account
     * @param password
     * @param model
     * @return
     */
    @RequestMapping("/login")
    public String login(String account, String password, Model model,
                            HttpSession httpSession, HttpServletResponse response,
                        @RequestParam(value = "remember", required = false) String remember) {
        String password1 = mathWinnerService.queryMathWinnerPasswordByAccount(account);
        if (account.equals("MathAdmin") && password.equals("123456")) {

            return "back_index";
        }
        if (password.equals(password1)) {
            httpSession.setAttribute("account", account);
            MathWinner mathWinner = mathWinnerService.queryMathWinnerByAccount(account);
            httpSession.setAttribute("mathWinner",mathWinner);

            // 检查是否勾选了“记住密码”
            if (remember != null && remember.equals("on")) {
                Cookie usernameCookie = new Cookie("account", account);
                Cookie passwordCookie = new Cookie("password", password);
                usernameCookie.setMaxAge(60 * 60 * 24 * 7); // 设置Cookie有效期为一周
                passwordCookie.setMaxAge(60 * 60 * 24 * 7);
                response.addCookie(usernameCookie);
                response.addCookie(passwordCookie);
            } else {
                // 如果未勾选“记住密码”，则删除相应的 Cookie
                Cookie usernameCookie = new Cookie("account", null);
                Cookie passwordCookie = new Cookie("password", null);
                usernameCookie.setMaxAge(0);
                passwordCookie.setMaxAge(0);
                response.addCookie(usernameCookie);
                response.addCookie(passwordCookie);
            }
            return "forward:/";
        } else {
            model.addAttribute("msg", "账号或密码错误，请重新登录！");
            return "login";
        }
    }

    /**
     * 退出登陆
     * @param httpSession
     * @return
     */
    @RequestMapping("/lgout")
    public String lgout(HttpSession httpSession){
        httpSession.setAttribute("account",null);
        httpSession.setAttribute("mathWinner",null);
        return "forward:/";
    }


    @RequestMapping("/gyw")
    public String gyw(HttpSession session, Model model, @RequestParam(defaultValue = "1",value = "pageNum") Integer pageNum){
        String account = (String) session.getAttribute("account");
        if (account!=null){
            PageHelper.startPage(pageNum,4);

            //查询博客列表
            List<IndexPage> MyBlogs= blogservice.getAllMyBlogs(account);
            //查询类型列表
            List<Type> myBlogTypes = typeservice.getAllTypes();

            PageInfo<IndexPage> myBlogPageInfo = new PageInfo<>(MyBlogs);
            PageInfo<Type> myBlogTypePageInfo = new PageInfo<>(myBlogTypes);
            model.addAttribute("blogPageInfo",myBlogPageInfo);
            model.addAttribute("blogTypePageInfo",myBlogTypePageInfo);
            return "Mathwinner";
        }

        return "login";
    }

    @RequestMapping("/myVideos")
    public String myVideos(HttpSession session){
        String account = (String) session.getAttribute("account");
        if (account!=null){
            return "myVideos";
        }
        return "login";
    }

    @RequestMapping("/goMyVideos")
    @ResponseBody
    public List<Video> goMyVideos(HttpSession session ,@RequestParam("page") int page){
        String account = (String) session.getAttribute("account");
        List<Video> videos = videoService.queryVideoByAccount(account,page);
        return videos;
    }


    @PostMapping("/aboutme")
    public String aboutme(HttpSession session,@RequestParam("img") MultipartFile img, String username,
                          @DateTimeFormat(pattern = "yyyy-MM-dd") Date registeTime,
                          @DateTimeFormat(pattern = "yyyy-MM-dd") Date birthday, String gender, String motto){
        // 保存文件到指定目录
        File targetFile = new File("D:\\JAVA\\project\\mathWin\\src\\main\\resources\\static\\img\\headimg\\", Objects.requireNonNull(img.getOriginalFilename()));
        try {
            img.transferTo(targetFile);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        String fileName = img.getOriginalFilename();// 获取文件名
        String account = (String) session.getAttribute("account");
        if (account!=null) {
            MathWinner mathWinner = new MathWinner(username,account,gender,registeTime,birthday,motto,"\\img\\headimg\\"+fileName);
            mathWinnerService.updateMathWinner(mathWinner);
            MathWinner mathWinner1 = mathWinnerService.queryMathWinnerByAccount(account);
            session.setAttribute("mathWinner",mathWinner1);
            VideoComment videoComment = new VideoComment();
            videoCommentService.updateMathWinner(videoComment,session);
            videoCommentService.updateMathWinner1(videoComment,session);
            return "forward:/gyw";
        }
        return "forward:/gyw";
    }

}

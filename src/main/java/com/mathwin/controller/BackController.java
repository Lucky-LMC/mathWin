package com.mathwin.controller;

import com.google.gson.Gson;
import com.mathwin.pojo.MathWinner;
import com.mathwin.pojo.TableData;
import com.mathwin.service.IBackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * program: MathWinVersionOne
 * <p>
 * author: Barry·Allen
 * <p>
 * create: 2024-03-26 09:50
 **/

@Controller
public class BackController {

    @Autowired
    @Resource
    private IBackService backService;

    @GetMapping("/backLogIn")
    public String goBackLogIn() {

        return "back_login";
    }

    @RequestMapping("/loginNew")
    @ResponseBody
    public Boolean toLogin(String username, String password) {

        return username.equals("MathAdmin") && password.equals("123456");
    }

    @GetMapping("/indexNew")
    public String goIndex() {

        return "back_index";
    }

    @GetMapping("/welcome")
    public String goWelcome() {

        return "back_welcome";
    }

    @GetMapping("/proList")
    public ModelAndView goProList() {

        ModelAndView mv = new ModelAndView();
        //List<Book> list = bookService.bookList();
        //mv.addObject("list", list);
        mv.setViewName("back_proList");
        //InternalResourceViewResolver
        return mv;
    }

    @GetMapping("/backUserList")
    public ModelAndView goBackUserList() {

        ModelAndView mv = new ModelAndView();
        //List<Book> list = bookService.bookList();
        //mv.addObject("list", list);
        mv.setViewName("back_userList");
        //InternalResourceViewResolver
        return mv;
    }

    @RequestMapping("/backUserListByPage")
    @ResponseBody
    public TableData backUserListByPage(@RequestParam("page") int page, @RequestParam("limit") int pageSize) {

        List<MathWinner> backUserListNew = null;

        backUserListNew = backService.backUserListByPage(page, pageSize);

        TableData tableData = new TableData();
        tableData.setData(backUserListNew);
        tableData.setCount(backService.countBackUserList()); // 5
        return tableData;
    }

    // 首页EChart图
    @RequestMapping("/getPieData")
    @ResponseBody
    public List<Map> getPieData(){
        List<Map> list = backService.countProblemByLabel();
        System.out.println(list);
        return list;
    }

    @RequestMapping("/getBarData")
    @ResponseBody
    public Map<String, Map> getBarData() {
        Map<String,Map> map = backService.countProblemByChapter();
//        System.out.println(backService);
        //获取所有出版社的名字
        //List list = new ArrayList<Object>();
        //list.add(list);
        Map map1 = new HashMap<String, Object>();
        System.out.println(map.keySet());
        map1.put("data1", map.keySet());
        //存储每个出版社图书的数量
        List list = new ArrayList<Object>();
        List list1 = new ArrayList<Object>();

        //获取每个出版社的图书量
        for(String s:map.keySet()) {
            Map m = map.get(s);//根据key值获取value值
            //根据内部map获取图书量
            Long num = (Long) m.get("value");
            Long num1 = (Long) m.get("value1");
            list.add(num);
            list1.add(num1);
        }
        map1.put("data2", list);
        map1.put("data3", list1);
        System.out.println("=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=");
        System.out.println(map);
        System.out.println("=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=");
        return map1;
    }

    @RequestMapping("/queryHallOfFame")
    @ResponseBody
    public String queryHallOfFame() {

        Gson gson = new Gson();
        System.out.println("sssssssssssssssssssssssssssssssssssssssssssss");
        System.out.println(backService.queryHallOfFame());
        return gson.toJson(backService.queryHallOfFame());
    }

    @GetMapping("/goHallOfFame")
    public String goHallOfFame() {

        return "fame_hall";
    }

}

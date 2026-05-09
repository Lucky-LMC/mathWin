package com.mathwin.controller;

import com.mathwin.pojo.MathWinner;
import com.mathwin.pojo.Problem;
import com.mathwin.pojo.TableData;
import com.mathwin.pojo.Video;
import com.mathwin.service.IProblemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;



@Controller
public class ProblemController {

    @Autowired
    private IProblemService problemService;

    @Autowired
    private HttpServletRequest request;

    @Autowired
    private HttpSession sessionBackUp;

    // 跳转到problem.html页面
    @GetMapping("/problem")
    public String goProblem(HttpSession session) {

        MathWinner mathWinner = (MathWinner) session.getAttribute("mathWinner");

//        session.setAttribute("account", mathWinner.getAccount()); // 用户账号
//        session.setAttribute("usernameB", mathWinner.getUsername()); // 用户名
//        session.setAttribute("headimg", mathWinner.getHeadimg()); // 头像路径

        return "problem";
    }
    @GetMapping("/problemTwo")
    public String goProblemTwo(HttpSession session, @RequestParam(value = "search", required = false) String search) {

        System.out.println(search + "===============================");

        if (search != null) {
            session.setAttribute("search", search);
        }
        return "problem";
    }
    @GetMapping("/problemThree")
    public String goProblemThree(HttpSession session, @RequestParam(value = "chapter", required = false) String chapter) {

        System.out.println(chapter + "===============================");

        if (chapter != null) {
            session.setAttribute("chapter", chapter);
        }
        return "problem";
    }

    // 查
    @RequestMapping("/queryProblemByPage")
    @ResponseBody
    public TableData queryProblemListByPage(HttpSession session, @RequestParam("page") int page, @RequestParam("limit") int pageSize) {

        Object search = session.getAttribute("search");
        String searchString = null;
        if (search != null) {
            searchString = search.toString();
        }
        Object chapter = session.getAttribute("chapter");
        String chapterString = null;
        if (chapter != null) {
            chapterString = chapter.toString();
        }
        Object problemIds = session.getAttribute("problemIdList");
        List<Integer> problemIdList = null;
        if (problemIds != null) {
            problemIdList = (List<Integer>) problemIds;
        }
        Object userPassIds = session.getAttribute("userPassList");
        List<Integer> userPassList = null;
        if (userPassIds != null) {
            userPassList = (List<Integer>) userPassIds;
        }
        Object userNotPassIds = session.getAttribute("userNotPassList");
        List<Integer> userNotPassList = null;
        if (userNotPassIds != null) {
            userNotPassList = (List<Integer>) userNotPassIds;
        }

        session.setAttribute("search", null);
        session.setAttribute("chapter", null);
        session.setAttribute("problemIdList", null);
        session.setAttribute("userPassList", null);
        session.setAttribute("userNotPassList", null);

//        HttpSession requestSession = request.getSession();
//        requestSession.invalidate(); // 销毁当前会话的 Session

        System.out.println(search + "+++++++++++++++++++++++++++++++++++");
        System.out.println(chapter + "++++++++++++++++++++++++++++++++++");
        System.out.println(problemIdList + "++++++++++++++++++++++++++++");
        System.out.println("用户通过题目的id集：" + userPassList);
        System.out.println("需要剔除题目的id集：" + userNotPassList);

        List<Problem> problemList = null;
        // 判断是否是查询部分
        if (searchString != null && !searchString.isEmpty()) {
            problemList = problemService.queryProByLabelPage(searchString, page, pageSize);
        } else if (chapterString != null && !chapterString.isEmpty()) {
            problemList = problemService.queryProByChapterPage(chapterString, page, pageSize);
        } else if (problemIdList != null && !problemIdList.isEmpty()) {
            problemList = problemService.queryProByIdsPage(problemIdList, page, pageSize);
        } else if (userPassList != null && !userPassList.isEmpty()) {
            problemList = problemService.queryProByIdsPage(userPassList, page, pageSize);
        } else if (userNotPassList != null && !userNotPassList.isEmpty()) {
            problemList = problemService.queryProNotIdsPage(userNotPassList, page, pageSize);
            System.out.println("I am here ！！！");
            System.out.println(problemList);
        } else {
            problemList = problemService.problemListByPage(page, pageSize);
        }
        TableData tableData = new TableData();
        tableData.setData(problemList);

        // 判断获取不同的个数从而用于分页操作
        if (searchString != null && !searchString.isEmpty()) {
            tableData.setCount(problemService.countProblemListByLabel(searchString));
        } else if (chapterString != null && !chapterString.isEmpty()) {
            tableData.setCount(problemService.countProblemListByChapter(chapterString));
        } else if (problemIdList != null && !problemIdList.isEmpty()) {
            tableData.setCount(problemService.countqueryProByIds(problemIdList));
        } else if (userPassList != null && !userPassList.isEmpty()) {
            tableData.setCount(problemService.countqueryProByIds(userPassList));
        } else if (userNotPassList != null && !userNotPassList.isEmpty()) {
            System.out.println(problemService.countQueryProNotIds(userNotPassList) + "4567");
            tableData.setCount(problemService.countQueryProNotIds(userNotPassList));
        } else {
            tableData.setCount(problemService.countProblemList()); // 5
        }
        return tableData;
    }

    // 测试用例
    @GetMapping("/test")
    @ResponseBody
    public List<Problem> test(HttpSession session) {

        List<Integer> problemIdList = (List<Integer>) session.getAttribute("problemcIdList");
        System.out.println("33333333333333333333333333333333");
        System.out.println(problemIdList);

        return problemService.queryProByIds(problemIdList);
    }

//    //自定义生成一键生成题集
//    @RequestMapping("/problemSelect")
//    public String problemSelect(Model model){
////        List<Problem> problems = problemService.problemList();
////        model.addAttribute("problems",problems);
//        return "problemselect";
//    }
//
//    @RequestMapping("/problemDemo")
//    @ResponseBody
//    public List<Problem> problemDemo(){
//        List<Problem> problems = problemService.problemList();
//        return problems;
//    }
//
//    @PostMapping("/problemShow")
//    public String problemShow(@RequestParam(name = "chapter") List<String> chapter,@RequestParam("quantity")Integer quantity){
//        System.out.println(quantity);
//        System.out.println(chapter);
//        if (chapter == null) {
//            // 处理章节为空的情况，可以给一个默认值或者进行其他处理
//            chapter = new ArrayList<>(); // 给一个空数组作为默认值
//        }
//
//        List<Problem> problems = problemService.queryProblemByChapter(chapter);
//
//        List<Integer> problemIds = new ArrayList<>();
//        for(Problem problem : problems) {
//            problemIds.add(problem.getId());
//        }
//        System.out.println(problems);
//        System.out.println(problemIds);
//        System.out.println("-----------------------------------------------------------------");
//        Random random = new Random();
//        List<Integer> listId = new ArrayList<>();
//        for (int i = 0; i < quantity; i++) {
//            int randomNumber = random.nextInt(problems.size());
//            System.out.println(problems.get(randomNumber));
//            System.out.println(problems.get(randomNumber).getId());
//            listId.add(problems.get(randomNumber).getId());
//        }
//        System.out.println(listId);
//
//        return "t";
//    }

}
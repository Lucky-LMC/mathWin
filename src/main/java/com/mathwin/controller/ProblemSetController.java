package com.mathwin.controller;

import com.google.gson.Gson;
import com.mathwin.pojo.ProblemSet;
import com.mathwin.service.IProblemSetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.util.Arrays;
import java.util.List;

/**
 * program: MathWinVersionOne
 * <p>
 * author: Barry·Allen
 * <p>
 * create: 2023-12-30 12:53
 **/

@Controller
public class ProblemSetController {

    @Autowired
    private IProblemSetService problemSetService;

    @Autowired
    private HttpSession problemSetSession;

    @GetMapping("/problemFour/{id}")
    public String goProblemFour(HttpSession session, @PathVariable("id") Integer id) {

        ProblemSet problemSet = problemSetService.problemSet(id);

        String[] splitProblemSet1 = problemSet.getProblemsone().split(",");
        String[] splitProblemSet2 = problemSet.getProblemstwo().split(",");
        String[] splitProblemSet3 = problemSet.getProblemsthree().split(",");
        String[] splitProblemSet = new String[splitProblemSet1.length + splitProblemSet2.length + splitProblemSet3.length];
        System.arraycopy(splitProblemSet1, 0, splitProblemSet, 0, splitProblemSet1.length);
        System.arraycopy(splitProblemSet2, 0, splitProblemSet, splitProblemSet1.length, splitProblemSet2.length);
        System.arraycopy(splitProblemSet3, 0, splitProblemSet, splitProblemSet1.length + splitProblemSet2.length, splitProblemSet3.length);

        System.out.println("===================================");
        System.out.println(Arrays.toString(splitProblemSet));

        Integer[] problemIdListTemp = new Integer[splitProblemSet.length];
        for (int i = 0; i < splitProblemSet.length; i++) {
            problemIdListTemp[i] = Integer.parseInt(splitProblemSet[i]);
        }
        List<Integer> problemIdList = Arrays.asList(problemIdListTemp);

        System.out.println("++++++++++++++++++++++++++++++++++++");
        for (Integer i: problemIdList) System.out.println(i);

        session.setAttribute("problemIdList", problemIdList);

        return "problem";
    }

    @RequestMapping("/queryProblemSetByAc")
    @ResponseBody
    public String queryProblemSetByAc(@RequestParam(value = "account", required = false) String account) {

        Gson gson = new Gson();
        return gson.toJson(problemSetService.queryProblemSetByAc(account));
    }

    @GetMapping("/problemAdd")
    public String goProblemAdd(@RequestParam("id") Integer id) {

        problemSetSession.setAttribute("id", id);
        return "problem_add";
    }

    @RequestMapping("/addProblem")
    public String addProblem(@RequestParam(value = "selectedProblemSet", required = false) String[] selectedProblemSet) {

        for (String s: selectedProblemSet) System.out.println(s); // 题集的id

        Integer id = (Integer) problemSetSession.getAttribute("id"); // 需要加入题集的题目的id
        System.out.println(id + "333333333333333333333333333333333");

        Integer[] selectedProblemSetInt = new Integer[selectedProblemSet.length];
        for (int i = 0; i < selectedProblemSet.length; i ++) {
            selectedProblemSetInt[i] = Integer.parseInt(selectedProblemSet[i]);

            String problemsthree = problemSetService.problemSet(selectedProblemSetInt[i]).getProblemsthree();
            String problemThreeNew = problemsthree + id + ",";
            System.out.println(problemThreeNew);

            // 执行向选中题集添加指定题目的sql语句的代码（根据id和新的problemthree来替换旧的题集3）
            int i1 = problemSetService.modifyProblemSet(selectedProblemSetInt[i], problemThreeNew);
            if (i1 <= 0) return "failure";
        }

        return "success";
    }

    @GetMapping("/problemSetAdd")
    public String goProblemSetAdd() {

        return "/problemSet_add";
    }

    @RequestMapping("/addProblemSet")
    public String addProblemSet(@RequestParam("name") String name) {

        System.out.println(name);
        Integer id = (Integer) problemSetSession.getAttribute("id"); // 需要加入题集的题目的id
        System.out.println(id + "333333333333333333333333333333333");
        String account = (String) problemSetSession.getAttribute("account");
        System.out.println(account);

        String idNew = id.toString() + ",";

        // 新增题集并将指定的题目加入到新题集中
        int i = problemSetService.addProblemSet(name, idNew, account);
        if (i > 0) {
            return "success";
        } else {
            return "failure";
        }
    }
}

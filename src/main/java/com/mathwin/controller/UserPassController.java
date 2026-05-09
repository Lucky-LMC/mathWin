package com.mathwin.controller;

import com.google.gson.Gson;
import com.mathwin.pojo.LenUserPass;
import com.mathwin.pojo.UserPass;
import com.mathwin.service.IUserPassService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.Arrays;
import java.util.List;

/**
 * program: MathWinVersionOne
 * <p>
 * author: Barry·Allen
 * <p>
 * create: 2024-01-01 15:40
 **/

@Controller
public class UserPassController {

    @Autowired
    private IUserPassService userPassService;

    @GetMapping("/problemFive")
    public String goProblemFive(HttpSession session) {

        String account = (String) session.getAttribute("account");
        System.out.println("five:" + account);

        UserPass userPass = userPassService.userPass(account);

        // --------------------------------------------------copy ProblemSetController
        String[] splitProblemSet1 = userPass.getProblemsone().split(",");
        String[] splitProblemSet2 = userPass.getProblemstwo().split(",");
        String[] splitProblemSet3 = userPass.getProblemsthree().split(",");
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
        List<Integer> userPassList = Arrays.asList(problemIdListTemp);

        System.out.println("++++++++++++++++++++++++++++++++++++");
        for (Integer i: userPassList) System.out.println(i);

        session.setAttribute("userPassList", userPassList);

        return "problem";
    }

    @GetMapping("/problemSix")
    public String goProblemSix(HttpSession session) {

        String account = (String) session.getAttribute("account");
        System.out.println("five:" + account);

        UserPass userPass = userPassService.userPass(account);

        // --------------------------------------------------copy ProblemSetController
        String[] splitProblemSet1 = userPass.getProblemsone().split(",");
        String[] splitProblemSet2 = userPass.getProblemstwo().split(",");
        String[] splitProblemSet3 = userPass.getProblemsthree().split(",");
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
        List<Integer> userNotPassList = Arrays.asList(problemIdListTemp);

        System.out.println("++++++++++++++++++++++++++++++++++++");
        for (Integer i: userNotPassList) System.out.println(i);

        session.setAttribute("userNotPassList", userNotPassList);

        return "problem";
    }

    @RequestMapping("/rank")
    @ResponseBody
    public String getRank(@RequestParam(value = "account", required = false) String account) {

        List<LenUserPass> prosOfAll = userPassService.queryLens();
        LenUserPass pros = userPassService.queryLenByAc(account);

        System.out.println(prosOfAll.toString() + "===============" + pros);

        int ans = 0;
        for (LenUserPass len: prosOfAll) {
            if (len.getLen1() + len.getLen2() + len.getLen3() >
                    pros.getLen1() + pros.getLen2() + pros.getLen3()) {
                ans ++;
            }
        }
        ans = ans + 1; // 前面有ans个人 故我的排名为ans + 1
        Gson gson = new Gson();
        return gson.toJson(ans);
    }

    @PostMapping("/pass")
    @ResponseBody
    public String getPass(@RequestParam(value = "account", required = false) String account) {

        UserPass userPass = userPassService.userPass(account);

        // --------------------------------------------------copy ProblemSetController
        String[] splitProblemSet1 = userPass.getProblemsone().split(",");
        String[] splitProblemSet2 = userPass.getProblemstwo().split(",");
        String[] splitProblemSet3 = userPass.getProblemsthree().split(",");
        String[] splitProblemSet = new String[splitProblemSet1.length + splitProblemSet2.length + splitProblemSet3.length];
        System.arraycopy(splitProblemSet1, 0, splitProblemSet, 0, splitProblemSet1.length);
        System.arraycopy(splitProblemSet2, 0, splitProblemSet, splitProblemSet1.length, splitProblemSet2.length);
        System.arraycopy(splitProblemSet3, 0, splitProblemSet, splitProblemSet1.length + splitProblemSet2.length, splitProblemSet3.length);

        System.out.println("===================================");
        System.out.println(Arrays.toString(splitProblemSet));

        int length = splitProblemSet.length;
        return Integer.toString(length);
    }

}

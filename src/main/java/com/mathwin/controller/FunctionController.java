package com.mathwin.controller;

import com.google.gson.Gson;
import com.mathwin.pojo.Problem;
import com.mathwin.pojo.ProblemParse;
import com.mathwin.pojo.TableData;
import com.mathwin.pojo.UserPass;
import com.mathwin.service.IGenerateProService;
import com.mathwin.service.IProblemParseService;
import com.mathwin.service.IProblemService;
import com.mathwin.service.IUserPassService;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

/**
 * program: MathWinVersionOne
 * <p>
 * author: Barry·Allen
 * <p>
 * create: 2024-02-24 10:47
 **/

@Controller
public class FunctionController {

    @Autowired
    private IProblemService problemService;

    @Autowired
    private IUserPassService userPassService;

    @Autowired
    private IGenerateProService generateProService;

    @Autowired
    private IProblemParseService problemParseService;

    @GetMapping("/weakGenerate")
    public String goProblemAdd() {

//        problemSetSession.setAttribute("id", id);
        return "weak_generate";
    }

    @RequestMapping("/generateProblemSet")
    public String generateProblemSet(HttpSession session, @RequestParam(value = "generate", required = false) Integer generate, @RequestParam(value = "name", required = false) String name) {

        System.out.println("ustc");
        System.out.println(session.getAttribute("account"));
        System.out.println(generate);
        System.out.println("ustc");

        String account = (String) session.getAttribute("account");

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

        Integer[] splitProblemSetInt = new Integer[splitProblemSet.length];
        for (int i = 0; i < splitProblemSet.length; i++) {
            splitProblemSetInt[i] = Integer.parseInt(splitProblemSet[i]);
        }
        System.out.println("uuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuu");
        System.out.println(Arrays.toString(splitProblemSetInt));

        List<Integer> splitProblemSetList = new ArrayList<>();
        for(int item: splitProblemSetInt){
            splitProblemSetList.add(item);
        }
        System.out.println("sssssssssssssssssssssssssssssssssss");
        System.out.println(splitProblemSetList);

        // 查询用户未通过的题目
        List<Problem> problemListNotP = problemService.queryProNotIds(splitProblemSetList);
        System.out.println(problemListNotP);

        // 将未通过题目的id抽取出来
        List<Integer> ids = new ArrayList<>();
        for (Problem p: problemListNotP) {
            ids.add(p.getId());
        }
        System.out.println("ttttttttttttttttttttttttttttttttttt");
        System.out.println(ids);

        // 根据用户输入的题目数 从未通过的题目中选取题目
        Boolean[] st = new Boolean[100];
        for (int i = 0; i < 100; i ++) {
            st[i] = false;
        }
        System.out.println("ccccccccccccccccccccccccccccccccccc");

        List<Integer> finalGeneratePro = new ArrayList<>();
        for (int i = 0; i < generate; i ++) {
            int index = (int) (Math.random() * ids.size());

            if (st[index]) {
                i --;
                continue;
            }

            st[index] = true;
            finalGeneratePro.add(ids.get(index));
            System.out.println(ids.get(index));;
        }
        System.out.println("uuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuu");
        System.out.println(finalGeneratePro);

//        session.setAttribute("finalGeneratePro", finalGeneratePro);

        // 向generatepro表中添加随机生成的题目数据
        String finalGenerateProStr = finalGeneratePro.stream()
                .map(Object::toString)
                .collect(Collectors.joining(","));
        System.out.println("2024-3-11---------------------------");
        System.out.println(finalGenerateProStr);

        String formatDate = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss").format(new Date());
        System.out.println("2024-3-11---------------------------");
        System.out.println(generate + "---" + name + "---" + formatDate);

        int ans = generateProService.addGeneratePro(name, finalGenerateProStr, formatDate);
        if (ans > 0) {
            return "success";
        } else {
            return "failure";
        }

    }

    @RequestMapping("/queryGeneratePro")
    @ResponseBody
    public String queryGeneratePro() {

        Gson gson = new Gson();
        return gson.toJson(generateProService.generateProList());
    }

    @RequestMapping("/queryGenerateProblemByPage")
    @ResponseBody
    public TableData queryGenerateProblemByPage(HttpSession session, @RequestParam("page") int page, @RequestParam("limit") int pageSize) {

//        List<Integer> finalGeneratePro = (List<Integer>) session.getAttribute("finalGeneratePro");
//        System.out.println("sssssssssssssssssssssssssssssssssss");
//        System.out.println(finalGeneratePro);
//        List<Problem> generateProblemList = problemService.queryProByIdsPage(finalGeneratePro, page, pageSize);
//
//        TableData tableData = new TableData();
//        tableData.setData(generateProblemList);
//        tableData.setCount(problemService.countqueryProByIds(finalGeneratePro));

        System.out.println("2024-3-11---------------------------");
        System.out.println(session.getAttribute("generateProId"));
        Integer id = (Integer) session.getAttribute("generateProId");

        String finalGeneratePro = generateProService.queryGenerateProById(id);
        System.out.println("2024-3-12---------------------------");
        System.out.println(finalGeneratePro);

        String[] finalGenerateProArr = finalGeneratePro.split(",");
        List<Integer> finalGenerateProList = new ArrayList<>();
        for (String s : finalGenerateProArr) {
            finalGenerateProList.add(Integer.parseInt(s));
        }
        System.out.println("2024-3-12---------------------------");
        System.out.println(finalGenerateProList);

        List<Problem> generateProblemList = problemService.queryProByIdsPage(finalGenerateProList, page, pageSize);

        TableData tableData = new TableData();
        tableData.setData(generateProblemList);
        tableData.setCount(problemService.countqueryProByIds(finalGenerateProList));

        return tableData;
    }

    @GetMapping("/goGeneratePro")
    public String goGeneratePro(HttpSession session, @RequestParam(value = "id", required = false) Integer id) {

        System.out.println("2024-3-11---------------------------");
        System.out.println("该随机题集的id为：" + id);

        session.setAttribute("generateProId", id);

        return "generate_pro";
    }

    @GetMapping("/goHistory")
    public String goHistory() {

        return "history_generate";
    }

    // ----------------------------
    //自定义生成一键生成题集
    @RequestMapping("/problemSelect")
    public String problemSelect(Model model){
        List<Problem> problems = problemService.problemList();
        model.addAttribute("problems",problems);
        return "problem_select";
    }

    @PostMapping("/problemShow")
    public String problemShow(@RequestParam("name") String name, @RequestParam(value = "chapter", required = false) List<String> chapter,@RequestParam("quantity")Integer quantity){
        System.out.println(quantity);
        System.out.println(chapter);
        if (chapter == null) {
            // 处理章节为空的情况，可以给一个默认值或者进行其他处理
            chapter = new ArrayList<>(); // 给一个空数组作为默认值
        }

        List<Problem> problems = generateProService.queryProblemByChapter(chapter);

        List<Integer> problemIds = new ArrayList<>();
        for(Problem problem : problems) {
            problemIds.add(problem.getId());
        }
        System.out.println(problems);
        System.out.println(problemIds);
        System.out.println("-----------------------------------------------------------------");
        Random random = new Random();
        List<Integer> listId = new ArrayList<>();

        Boolean[] st = new Boolean[100];
        for (int i = 0; i < 100; i ++) {
            st[i] = false;
        }
        for (int i = 0; i < quantity; i++) {
            int randomNumber = random.nextInt(problems.size());
            if (st[randomNumber]) {
                i --;
                continue;
            }
            System.out.println(problems.get(randomNumber));
            System.out.println(problems.get(randomNumber).getId());
            listId.add(problems.get(randomNumber).getId());
        }
        System.out.println(listId);

        String problemIdsStr = listId.stream()
                .map(Object::toString)
                .collect(Collectors.joining(","));
        String formatDate = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss").format(new Date());
        int ans = generateProService.addGeneratePro(name, problemIdsStr, formatDate);
        if (ans > 0) {
            return "success";
        } else {
            return "failure";
        }
    }

    @RequestMapping("/problemDemo")
    @ResponseBody
    public List<Problem> problemDemo(){

        return problemService.problemList();
    }

    // ---------------------------
    @GetMapping("/OneQuestion")
    public String OneQuestion(){

        Integer oneProId = generateProService.OneQuestion().getId();
        System.out.println(generateProService.OneQuestion());
        return "redirect:/editorShow?id="+oneProId;
    }

    // 选择题模块--------------------
    @GetMapping("/choiceQuestionContent")
    @ResponseBody
    public String choiceQuestionContent(@RequestParam(value = "id", required = false) Integer id) {

        System.out.println("00000000000000000000");
        System.out.println(id);
        String content = problemService.queryContentById(id);

        System.out.println("00000000000000000000");
        System.out.println(content);

        String[] contentArr = content.split(",");
        List<String> contentList = new ArrayList<>(Arrays.asList(contentArr));

//        ChoiceQuestion choiceQuestion = new ChoiceQuestion();
//        choiceQuestion.setQuestion(contentArr[0]);
//        choiceQuestion.setChoiceA(contentArr[1]);
//        choiceQuestion.setChoiceB(contentArr[2]);
//        choiceQuestion.setChoiceC(contentArr[3]);
//        choiceQuestion.setChoiceD(contentArr[4]);

        System.out.println("111111111111111111111");
        System.out.println(contentList);

        Gson gson = new Gson();
        return gson.toJson(contentList);
    }

    @GetMapping("/getAnswer")
    @ResponseBody
    public String getAnswer(@RequestParam(value = "id", required = false) Integer id) {

        ProblemParse proParse = problemParseService.proParse(id, "官方");
        String parseOfficial = proParse.getParse();

        System.out.println("今天是周二");
        System.out.println(parseOfficial);

        Gson gson = new Gson();
        return gson.toJson(parseOfficial);
    }

    @GetMapping("/getCheck")
    @ResponseBody
    public String getCheck(@RequestParam(value = "id", required = false) Integer id) {

        String answer = generateProService.getAnswerById(id);

        Gson gson = new Gson();
        return gson.toJson(answer);
    }

}

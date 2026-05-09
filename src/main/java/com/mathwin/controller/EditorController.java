package com.mathwin.controller;

import com.google.gson.Gson;
import com.mathwin.service.IProblemParseService;
import com.mathwin.service.IProblemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

/**
 * program: MathWinVersionOne
 * <p>
 * author: Barry·Allen
 * <p>
 * create: 2023-12-27 11:09
 **/

@Controller
public class EditorController {

    @Autowired
    private IProblemService problemService;

    @Autowired
    private IProblemParseService problemParseService;

    @Autowired
    private HttpServletRequest request;

    @Autowired
    private HttpSession editorSession;

    @GetMapping("/editor")
    public String goEditor() {

        return "editor";
    }

    @GetMapping("/editorShow")
    public String goEditorShow(HttpSession session, @RequestParam("id") Integer id, @RequestParam(value = "label", required = false) String label) {

        session.setAttribute("id", id);
        session.setAttribute("label", label);

        System.out.println("id: " + id + "---" + "label: " + label);
//        System.out.println(label.charAt(0) + "---" + label.charAt(1));

        if (label != null && label.charAt(0) == 'c' && label.charAt(1) == 'q') {
            return "choice_question";
        } else {
            return "editor_show";
        }

    }


    @GetMapping("/editorShowOfficial")
    public String goEditorShowOfficial(HttpSession session, @RequestParam("id") Integer id) {

        session.setAttribute("official", "official");

        return "editor_show";
    }

    @GetMapping("/editorShowSelf")
    public String goEditorShowSelf(HttpSession session, @RequestParam("id") Integer id) {

        session.setAttribute("self", "self");

        return "editor_show";
    }

    @RequestMapping("/proDetail")
    @ResponseBody
    public String proDetail(HttpSession session) {

        Gson gson = new Gson();

        Object official = session.getAttribute("official");
        Object self = session.getAttribute("self");
        Object id = session.getAttribute("id");
        Object account = session.getAttribute("account");

        session.setAttribute("official", null);
        session.setAttribute("self", null);

//        HttpSession requestSession = request.getSession();
//        requestSession.invalidate();

        if (official != null) {
            System.out.println("1");
            System.out.println(problemParseService.proParse((Integer) id, "官方"));
            return gson.toJson(problemParseService.proParse((Integer) id, "官方").getParse());
        } else if (self != null) {
            System.out.println("2");
            System.out.println(account.toString());
            System.out.println("33");
            return gson.toJson(problemParseService.proParse((Integer) id, (String) account).getParse());
        } else {
            System.out.println("3");
            return gson.toJson(problemService.queryContentById((Integer) id));
        }
    }

    @GetMapping("/mathEditor")
    public String goMathEditor() {

        return "math_editor";
    }

    @RequestMapping("/addParse")
    public String addParse(HttpSession session, @RequestParam(value = "parse", required = false) String parse) {
        // 更新题解的sql操作
        int i = problemParseService.modifyParse(Integer.parseInt(session.getAttribute("id").toString()), session.getAttribute("account").toString(), parse);
        if (i > 0) {
            System.out.println("更新题解成功-succeed!");
        } else {
            System.out.println("更新题解失败-fail!");
        }

        return "forward:/editorShow?id=" + Integer.parseInt(session.getAttribute("id").toString());
    }

}

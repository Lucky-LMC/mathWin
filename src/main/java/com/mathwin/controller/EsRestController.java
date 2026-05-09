package com.mathwin.controller;
import com.mathwin.pojo.EsCodeNote;
import com.mathwin.service.impl.CodeNoteService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/es")
@Slf4j
@RequiredArgsConstructor
public class EsRestController {

    @Autowired
    private CodeNoteService noteService;

    @GetMapping("/codeNote")
    public String codeNoteView(){
        return "code_note";
    }

    @ResponseBody
    @PostMapping("/init")
    public String  createIndex() {
        noteService.init();
        return  "init all notes success";
    }

    @GetMapping("/note/getByContent")
    @ResponseBody
    public List<EsCodeNote> getByContent(String  content) {
        List<EsCodeNote> esList = new ArrayList<EsCodeNote>();
        if("".equals(content)){
            esList = noteService.nodeList();
            return esList;
        }
        esList = noteService.getFromEsByContent(content);
        System.out.println(esList);
        return esList;
    }

    /**
     * 初始化查询所有的数据
     * @return
     */
    @GetMapping("/noteList")
    @ResponseBody
    public List<EsCodeNote> nodeList(){
        return noteService.nodeList();
    }


    /**
     * 跳转到详细页面
     * @param id
     * @return
     */

    @GetMapping("/noteDetail/{id}")
    public ModelAndView getEsById(@PathVariable("id") String id){
        ModelAndView mv = new ModelAndView("code_note_detail");
        EsCodeNote esCodeNote =  noteService.getEsById(id);
        mv.addObject("esCodeNote",esCodeNote);
        return mv;
    }
}

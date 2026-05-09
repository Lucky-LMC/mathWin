package com.mathwin.service.impl;
import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.mathwin.dao.CodeNoteMapper;
import com.mathwin.dao.CodeNoteRepository;
import com.mathwin.pojo.CodeNote;
import com.mathwin.pojo.EsCodeNote;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.elasticsearch.index.query.BoolQueryBuilder;
import org.elasticsearch.index.query.MatchQueryBuilder;
import org.elasticsearch.search.fetch.subphase.highlight.HighlightBuilder;
import org.springframework.data.elasticsearch.core.ElasticsearchRestTemplate;
import org.springframework.data.elasticsearch.core.SearchHit;
import org.springframework.data.elasticsearch.core.SearchHits;
import org.springframework.data.elasticsearch.core.query.NativeSearchQueryBuilder;
import org.springframework.data.elasticsearch.core.query.Query;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class CodeNoteService {
    private final ElasticsearchRestTemplate esRestTemplate;

    private final CodeNoteRepository codeNoteRepository;

    private final CodeNoteMapper noteMapper;
    //保存信息
    public Object saveNoteToEs(EsCodeNote codeNote){
        return codeNoteRepository.save(codeNote);
    }

    //查询所有信息
//    public List<CodeNote> nodeList(){
//        return  noteMapper.selectList(null);
//    }

    public void saveNotesToEs(List<EsCodeNote> codeNotes){
        codeNoteRepository.saveAll(codeNotes);
    }


    public List<EsCodeNote> nodeList(){
        List<EsCodeNote> esCodeNoteList = new ArrayList<>();
       Iterable<EsCodeNote> itor = codeNoteRepository.findAll();
        Iterator<EsCodeNote> iterList=  itor.iterator();
        while (iterList.hasNext()){
            esCodeNoteList.add(iterList.next());
        }
       return esCodeNoteList;
    }

    /**
     * 根据id查询数据
     * @param id
     * @return
     */
    public EsCodeNote getEsById(String id){
        Optional<EsCodeNote> codeNote = codeNoteRepository.findById(id);
        EsCodeNote code = codeNote.get();
        return code;
    }


    /**
     * 根据内容查询数据
     * @param content
     * @return
     */
    public List<EsCodeNote> getFromEsByContent(String content) {
        //高亮
        String preTag = "<font color='red'>";
        String postTag = "</font>";
        //通过或者的查询进行数据查询
        BoolQueryBuilder boolQueryBuilder = new BoolQueryBuilder().should(new MatchQueryBuilder("mdContent", content)).should(new MatchQueryBuilder("title", content));
        Query query = new NativeSearchQueryBuilder()
                .withQuery(boolQueryBuilder)
                .withHighlightFields(new HighlightBuilder.Field("*").preTags(preTag).postTags(postTag).requireFieldMatch(false)).build();
//        Query query1 = new NativeSearchQueryBuilder()
//                .withQuery(QueryBuilders.multiMatchQuery(content,"content","content.inner")).build();
//                .withQuery(QueryBuilders.queryStringQuery(content)).build();

        SearchHits<EsCodeNote> searchHits = esRestTemplate.search(query, EsCodeNote.class);
        List<EsCodeNote> list = new ArrayList<>();
        for(SearchHit<EsCodeNote> searchHit:searchHits){
            //获取高亮的信息
            Map<String,List<String>> highlightFields = searchHit.getHighlightFields();
            if(highlightFields.get("mdContent")!=null){
                searchHit.getContent().setMdContent(highlightFields.get("mdContent").get(0));
            }
            if(highlightFields.get("title")!=null){
                searchHit.getContent().setTitle(highlightFields.get("title").get(0));
            }
            list.add(searchHit.getContent());
        }

        return list;
        //return search.stream().map(SearchHit::getContent).collect(Collectors.toList());

    }

    public void init() {
        List<CodeNote> codeNotes = noteMapper.selectList(Wrappers.lambdaQuery(CodeNote.class));
        List<EsCodeNote> esCodeNotes = BeanUtil.copyToList(codeNotes, EsCodeNote.class);
        this.saveNotesToEs(esCodeNotes);
    }
}


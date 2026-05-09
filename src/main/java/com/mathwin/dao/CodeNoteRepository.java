package com.mathwin.dao;

import com.mathwin.pojo.EsCodeNote;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CodeNoteRepository extends ElasticsearchRepository<EsCodeNote, String> {
}

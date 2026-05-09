package com.mathwin.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Type {
    private Integer id;
    private String typeName;
    private List<Blog> blogs = new ArrayList<>();
}

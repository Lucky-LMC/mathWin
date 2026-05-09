package com.mathwin.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

//封装layui表格数据需要的格式
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TableData {
	private int code = 0;
	private String message="成功";
	private int count;
	private List data;
}

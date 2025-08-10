package com.example.demo.model;




import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DemoPageResult<T> {
    private Integer page;
    private Integer total;
    private Integer count;
    private List<T> data;
    private List<Map<String,String>> tableLabel;
    private String status = "200";
    private String message = "success";

    public void success() {
        this.status = "200";
        this.message = "success";
    }

    public void error(String message) {
        this.status = "500";
        this.message = message;
    }

    public static <T> DemoPageResult<T> success(List<T> dataList, int page, int size) {
        DemoPageResult<T> result = new DemoPageResult<>();
        result.setPage(page);
        result.setTotal(dataList.size());
        
        int from = (page - 1) * size;
        int to = Math.min(from + size, dataList.size());
        List<T> paginatedDataList = dataList.subList(from, to);
        
        result.setData(paginatedDataList);
        result.setCount(paginatedDataList.size());
        result.success();
        
        return result;
    }
}

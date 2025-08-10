package com.example.demo.model;




import java.util.List;
import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MonitorStaticPageResult<T> {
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
}

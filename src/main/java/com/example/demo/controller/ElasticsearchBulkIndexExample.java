//package com.example.demo.controller;
//
//import org.elasticsearch.action.bulk.BulkRequest;
//import org.elasticsearch.action.bulk.BulkResponse;
//import org.elasticsearch.action.index.IndexRequest;
//import org.elasticsearch.client.RequestOptions;
//import org.elasticsearch.client.RestHighLevelClient;
//import org.elasticsearch.common.xcontent.XContentType;
//
//import java.io.IOException;
//
//public class ElasticsearchBulkIndexExample {
//
//    private RestHighLevelClient client;
//
//    public ElasticsearchBulkIndexExample(RestHighLevelClient client) {
//        this.client = client;
//    }
//
//    public void bulkIndex() throws IOException {
//        BulkRequest bulkRequest = new BulkRequest();
//
//        // 创建索引请求
//        IndexRequest indexRequest1 = new IndexRequest("my_index")
//                .source("{\"field1\":\"value1\"}", XContentType.JSON);
//        IndexRequest indexRequest2 = new IndexRequest("my_index")
//                .source("{\"field2\":\"value2\"}", XContentType.JSON);
//        IndexRequest indexRequest3 = new IndexRequest("my_index")
//                .source("{\"field3\":\"value3\"}", XContentType.JSON);
//
//        // 将索引请求添加到批量请求
//        bulkRequest.add(indexRequest1);
//        bulkRequest.add(indexRequest2);
//        bulkRequest.add(indexRequest3);
//
//        // 执行批量请求
//        BulkResponse bulkResponse = client.bulk(bulkRequest, RequestOptions.DEFAULT);
//
//        // 处理响应
//        if (bulkResponse.hasFailures()) {
//            // 处理失败
//            System.out.println("Bulk indexing failed");
//        } else {
//            // 处理成功
//            System.out.println("Bulk indexing succeeded");
//        }
//    }
//}

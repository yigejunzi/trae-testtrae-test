package com.example.demo.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author jun
 * @date 2025-08-10
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PageRequst {

    private int page;
    private int size;


}

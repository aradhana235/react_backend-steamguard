package com.alphacore.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomerStatusDto {

    private String customerName;
    private String logDate;

    private Integer totalDevices;

    private Integer normalCount;
    private Integer blockedCount;
    private Integer partialLeakCount;
    private Integer fullLeakCount;
}
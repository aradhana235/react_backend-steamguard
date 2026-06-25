package com.alphacore.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TopProblematicTrapDto {

    private String type;
    private String customerName;
    private String trapName;
    private Long count;
}

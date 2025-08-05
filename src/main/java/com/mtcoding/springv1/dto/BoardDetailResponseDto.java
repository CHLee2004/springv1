package com.mtcoding.springv1.dto;

import lombok.Data;

@Data
public class BoardDetailResponseDto {
    private Integer id;
    private String title;
    private String content;
}

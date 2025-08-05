package com.mtcoding.springv1.dto;

import lombok.Data;
import org.springframework.stereotype.Component;

@Data
public class BoardSaveRequestDto {
    private String title;
    private String content;
}

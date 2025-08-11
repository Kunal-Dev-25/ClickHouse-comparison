package com.example.clickhouseanalytics.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class EventActionCount {
    private String eventName;
    private int totalCount;
}

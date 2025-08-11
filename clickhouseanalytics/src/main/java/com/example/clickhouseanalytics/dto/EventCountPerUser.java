package com.example.clickhouseanalytics.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class EventCountPerUser {
    private String userId;
    private int totalEvents;
}

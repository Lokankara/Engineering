package com.engineering.psych.domain.dto;

import lombok.Data;

import java.util.Date;

@Data
public class ErrorRecord {
    private Date timestamp;
    private String severity;
    private String description;
}

package com.example.DMS.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DocumentResponse {

    private Long id;
    private String fileName;
    private String status;
    private String downloadUrl;

}

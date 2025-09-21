package com.example.demo_create_api.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class StudentDto {
    public long id;
    public String name;
    public String emailId;

}

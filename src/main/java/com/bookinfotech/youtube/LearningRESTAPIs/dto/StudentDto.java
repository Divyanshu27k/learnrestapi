package com.bookinfotech.youtube.LearningRESTAPIs.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data //if this Annotaion auto create constructor and getter and setter
@AllArgsConstructor
@NoArgsConstructor
public class StudentDto {
    private  long id;
    private String name;
    private String email;
    private String mobileno;
    private String address;

//    public StudentDto(long id, String name, String email, String mobileno, String address) {
//        this.id = id;
//        this.name = name;
//        this.email = email;
//        this.mobileno = mobileno;
//        this.address = address;
//    }
//
//    public long getId() {
//        return id;
//    }
//
//    public void setId(long id) {
//        this.id = id;
//    }
//
//    public String getName() {
//        return name;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }
//
//    public String getEmail() {
//        return email;
//    }
//
//    public void setEmail(String email) {
//        this.email = email;
//    }
//
//    public String getMobileno() {
//        return mobileno;
//    }
//
//    public void setMobileno(String mobileno) {
//        this.mobileno = mobileno;
//    }
//
//    public String getAddress() {
//        return address;
//    }
//
//    public void setAddress(String address) {
//        this.address = address;
//    }
//
//    public StudentDto() {
//    }
}

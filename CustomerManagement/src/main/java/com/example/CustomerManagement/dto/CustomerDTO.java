package com.example.CustomerManagement.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CustomerDTO {
    private Long id;
    private String customerName;
    private String address1;
    private String address2;
    private Long cityId;
    private String email;
    private String phone;
    private String mobile;
    private String identificationNo;
    private String isLegal;
    private String isExistingCus;

}
package com.example.CustomerManagement.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.util.Date;

@Entity
@Getter
@Setter
@Table(name = "CUSTOMER", schema = "SYSTEM")
@AllArgsConstructor
@NoArgsConstructor
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_CUSTOMER", nullable = false)
    private Long idCustomer;

    @Column(name = "CUSTOMER_NAME", nullable = false)
    private String customerName;

    @Column(name = "ADDRESS1")
    private String address1;

    @Column(name = "ADDRESS2")
    private String address2;

    @Column(name = "CITY_ID")
    private Long cityId;

    @Column(name = "EMAIL")
    private String email;

    @Column(name = "PHONE")
    private String phone;

    @Column(name = "MOBILE")
    private String mobile;

    @Column(name = "CREATED_DATE", updatable = false)
    @Temporal(TemporalType.TIMESTAMP)
    @CreationTimestamp
    private Date createdDate;

    @Column(name = "CREATED_BY")
    private String createdBy;

    @Column(name = "IDENTIFICATION_NO")
    private String identificationNo;

    @Column(name = "IS_LEGAL", columnDefinition = "VARCHAR2(255 CHAR) DEFAULT 'N'")
    private String isLegal;

    @Column(name = "IS_EXISTING_CUS", columnDefinition = "VARCHAR2(255 CHAR) DEFAULT 'N'")
    private String isExistingCus;

}

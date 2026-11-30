package com.example.student.student.controller;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
@AllArgsConstructor
public class Order {

    private String orderId;
    private String customerName;
    private String customerEmail;
}

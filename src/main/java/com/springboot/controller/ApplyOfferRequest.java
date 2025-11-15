package com.springboot.controller;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApplyOfferRequest {
    private int cartValue;
    private int restaurantId;
    private int userId;
}
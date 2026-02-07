package com.priyanshi.my_spring_app.models;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Item {

    private int id;
    private String name;
    private double price;
}

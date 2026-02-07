package com.priyanshi.my_spring_app.controller;


import com.priyanshi.my_spring_app.models.Item;

import org.springframework.core.metrics.jfr.FlightRecorderApplicationStartup;
import org.springframework.web.bind.annotation.*;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;


import java.io.*;
import java.util.*;
@RestController
public class ItemController {

    private static final ObjectMapper objectMapper = new ObjectMapper();
    private final File file = new File("src/item.json");
    @GetMapping("/read")
    public List<Item> readItem() {
        List<Item> list = objectMapper.readValue(file, new TypeReference<List<Item>>() {

        });
        return list;
    }

    @GetMapping("/read/{id}")
    public Item readItemById(@PathVariable int id){
        List<Item> itemList= this.readItem().stream().filter(el->el.getId()==id).toList();
        if(itemList.isEmpty()){
            return null;
        }
        return itemList.get(0);
    }

    @PostMapping("/add")
    public Item addItem(@RequestBody Item item){
        List<Item> itemList=this.readItem();
        if(itemList.stream().anyMatch(el->el.getId()==item.getId())){
            return null;
        }
        else{
            itemList.add(item);
            objectMapper.writerWithDefaultPrettyPrinter().writeValue(file,itemList);
            return item;
        }
    }
}

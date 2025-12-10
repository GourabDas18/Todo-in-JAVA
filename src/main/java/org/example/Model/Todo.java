package org.example.Model;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class Todo {
    private Integer id;
    private String name;
    private String description;
    private Boolean isDone;

    public Todo(String name, String description){
        this.name = name;
        this.description = description;
        this.id = UUID.randomUUID().variant();
        this.isDone=false;
    }

    int getId(){
        return this.id;
    }

    String getName(){
        return this.name;
    }

    String getDescription(){
        return this.description;
    }

    void makeDone(){
        this.isDone=true;
    }

    void setDescription(String description){
        this.description = description;
    }

    void setName(String name){
        this.name = name;
    }

    public Map<String,Object> toJSON(){
        Map<String,Object> map = new HashMap<>();
        map.put("name",this.name);
        map.put("description",this.description);
        map.put("id",this.id);
        map.put("isDone",this.isDone);
        return map;
    }

}

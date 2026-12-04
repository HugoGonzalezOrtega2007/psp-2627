package com.pokemon_backend.domain;

public class Pokemon {
    private int id;
    private String name;
    private String type;
    private int base_experience;
    private int order;
    private int weight;

    public Pokemon(int id, int base_experience, String name, int order, String type, int weight) {
        this.base_experience = base_experience;
        this.id = id;
        this.name = name;
        this.order = order;
        this.type = type;
        this.weight = weight;
    }

    public int getBar_experience() {
        return base_experience;
    }
    public void setBar_experience(int bar_experience) {
        this.base_experience = bar_experience;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getOrder() {
        return order;
    }
    public void setOrder(int order) {
        this.order = order;
    }
    public String getType() {
        return type;
    }
    public void setType(String type) {
        this.type = type;
    }
    public int getWeight() {
        return weight;
    }
    public void setWeight(int weight) {
        this.weight = weight;
    }
}

package org.example.model;
import java.sql.Timestamp;

public class Topic {
    private int id;
    private String name;
    private Timestamp createdAt;
    private Timestamp updatedAt;

    public Topic(int id, String name) {
        this.id = id;
        this.name = name;
        this.createdAt = new Timestamp(System.currentTimeMillis());
        this.updatedAt =new Timestamp(System.currentTimeMillis());
    }

    public Topic(int id, String name, Timestamp createdAt, Timestamp updatedAt) {
        this.id = id;
        this.name = name;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public Timestamp getUpdatedAt() {
        return updatedAt;
    }

    public void setName(String name) {
        this.name = name;
        this.updatedAt = new Timestamp(System.currentTimeMillis());
    }
}

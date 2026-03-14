package org.example.model;
import java.sql.Timestamp;

public class Entry {
    private int id;
    private Topic topic;
    private String content;
    private Timestamp createdAt;
    private Timestamp updatedAt;

    public Entry(int id, Topic topic, String content) {
        this.id = id;
        this.topic = topic;
        this.content = content;
        this.createdAt = new Timestamp(System.currentTimeMillis());
        this.updatedAt = new Timestamp(System.currentTimeMillis());
    }

    public int getId() {
        return id;
    }

    public Topic getTopic() {
        return topic;
    }

    public String getContent() {
        return content;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public Timestamp getUpdatedAt() {
        return updatedAt;
    }

    public void setContent(String content) {
        this.content = content;
        this.updatedAt = new Timestamp(System.currentTimeMillis());
    }
}

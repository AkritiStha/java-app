package org.example.controller;
import org.example.model.Topic;
import org.example.model.dao.TopicDAO;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class TopicController {
    private List<Topic> topics = new ArrayList<>();
    private int topicIdCounter = 1;
    TopicDAO topicDAOObject = new TopicDAO();

    public Topic addTopic(String name) throws SQLException {
        Timestamp createdDate = new Timestamp(System.currentTimeMillis());
        Timestamp updatedDate = new Timestamp(System.currentTimeMillis());

        Topic topic = topicDAOObject.insertTopic(name, createdDate, updatedDate);

        return topic;
    }

    public List<Topic> getAllTopics() throws SQLException {
        List<Topic> topicList = topicDAOObject.selectTopics();
        return topics;
    }

    public Topic getTopicById(int id) {
        for (Topic t : topics) {
            if (t.getId() == id) return t;
        }
        return null;
    }
}
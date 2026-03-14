package org.example.model.dao;

import org.example.model.Topic;
import org.example.utils.DbConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TopicDAO {
    public Topic insertTopic(String name, Timestamp createdDate, Timestamp updatedDate) throws SQLException {
        String query = "INSERT INTO topic (name, createdDate, updatedDate)VALUE (?, ?, ?)";

        Connection conn = DbConnection.getConnection();
        PreparedStatement preparedStatement = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);
        preparedStatement.setString(1, name);
        preparedStatement.setTimestamp(2, createdDate);
        preparedStatement.setTimestamp(3, updatedDate);

        preparedStatement.executeUpdate();
        ResultSet rs= preparedStatement.getGeneratedKeys();


        while(rs.next()) {
            int id = rs.getInt(1);
            Topic topicObj = new Topic(id, name, createdDate, updatedDate);
            return topicObj;
        }
        return  null;
    }

    public List<Topic> selectTopics() throws SQLException{
        String query = "SELECT * FROM learninglogs";
        try(Connection conn = DbConnection.getConnection()
             PreparedStatement stmt = conn.prepareStatement(query);
        )}
            ResultSet rs = stmt.executeQuery();
            List<Topic> topicList = new ArrayList<>();

            while (rs.next())

    {
        int id = rs.getInt(1);
        String name = rs.getString(2);
        Timestamp createdDate = rs.getTimestamp(3);
        Timestamp updatedDate = rs.getTimestamp(4);

        Topic topicObj = new Topic(id, name, createdDate, updatedDate);
        topicList.add(topicObj);
    }
            return topicList;


}


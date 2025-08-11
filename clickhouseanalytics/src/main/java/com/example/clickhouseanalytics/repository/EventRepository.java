package com.example.clickhouseanalytics.repository;

import com.example.clickhouseanalytics.dto.EventActionCount;
import com.example.clickhouseanalytics.dto.EventCountPerUser;
import com.example.clickhouseanalytics.model.Event;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.List;

@Repository
public class EventRepository {
    // This class will contain methods to interact with the ClickHouse database
    // For example, methods to save events, retrieve events, etc.

    @Autowired
    @Qualifier("clickHouseDataSource")
    private DataSource dataSource;

    public void logEvent(Event event) {
        String sql = "INSERT INTO user_events (user_id, event_name, event_time, metadata) VALUES (?, ?, now(), ?)";

        try (Connection conn = dataSource.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, event.getUserId());
            stmt.setString(2, event.getEventName());
            stmt.setString(3, event.getMetadata());
            stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Event> getAllEvents() {
        List<Event> events = new ArrayList<>();
        String sql = "SELECT user_id, event_name, event_time, metadata FROM user_events";

        try (Connection conn = dataSource.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            var rs = stmt.executeQuery();

            while (rs.next()) {
                Event event = new Event();
                event.setUserId(rs.getString("user_id"));
                event.setEventName(rs.getString("event_name"));
                // Optionally store event_time if you wish
                event.setMetadata(rs.getString("metadata"));
                events.add(event);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return events;
    }

    public int getTotalEventCount() {
        String sql = "SELECT count(*) AS total FROM user_events";

        try (Connection conn = dataSource.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            var rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("total");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }

    public List<EventCountPerUser> getEventCountPerUser() {
        List<EventCountPerUser> result = new ArrayList<>();
        String sql = "SELECT user_id, count(*) AS total FROM user_events GROUP BY user_id";

        try (Connection conn = dataSource.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            var rs = stmt.executeQuery();
            while (rs.next()) {
                result.add(new EventCountPerUser(
                        rs.getString("user_id"),
                        rs.getInt("total")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }

    public List<EventActionCount> getTopActionsInLastXMinutes(int minutes) {
        List<EventActionCount> result = new ArrayList<>();
        String sql = "SELECT event_name, count(*) AS total FROM user_events " +
                "WHERE event_time >= now() - INTERVAL " + minutes + " MINUTE " +
                "GROUP BY event_name ORDER BY total DESC";

        try (Connection conn = dataSource.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            var rs = stmt.executeQuery();
            while (rs.next()) {
                result.add(new EventActionCount(
                        rs.getString("event_name"),
                        rs.getInt("total")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }

    public void bulkInsertEvents(List<Event> events) {
        String sql = "INSERT INTO user_events (user_id, event_name, event_time, metadata) VALUES (?, ?, now(), ?)";

        try (Connection conn = dataSource.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            for (Event event : events) {
                stmt.setString(1, event.getUserId());
                stmt.setString(2, event.getEventName());
                stmt.setString(3, event.getMetadata());
                stmt.addBatch();
            }
            stmt.executeBatch();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }




}

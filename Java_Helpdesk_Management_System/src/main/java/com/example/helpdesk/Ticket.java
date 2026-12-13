package com.example.helpdesk;

import java.sql.Timestamp;

public class Ticket {
    public int id;
    public String requester, subject, category, priority, description, status;
    public Timestamp createdAt;

    public Ticket(int id, String requester, String subject, String category,
                  String priority, String description, String status, Timestamp createdAt) {
        this.id = id; this.requester = requester; this.subject = subject;
        this.category = category; this.priority = priority; this.description = description;
        this.status = status; this.createdAt = createdAt;
    }
}

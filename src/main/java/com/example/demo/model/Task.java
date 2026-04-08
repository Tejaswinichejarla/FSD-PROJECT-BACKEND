package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "task")
public class Task {

    @Id
    private int id;

    @Column(nullable = false)
    private String title;

    @Column(name = "assigned_to", nullable = false)
    private String assignedTo;

    @Column(nullable = false)
    private String status;

    @Column(name = "project_id")
    private int projectId;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAssignedTo() { return assignedTo; }
    public void setAssignedTo(String assignedTo) { this.assignedTo = assignedTo; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public int getProjectId() { return projectId; }
    public void setProjectId(int projectId) { this.projectId = projectId; }
}
package com.example.quanlyxaydung.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.sql.Date;

@Data
@Entity
@Table(name = "task")
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_task")
    private int idTask ; // ma cong viec
    @Column(name = "name_task")
    private String nameTask; //ten cong viec
    @Column(name = "description", length = 100)
    private String Description; // mô tả
    @Column(name = "start_date")
    private Date startDate; // ngày bat đầu
    @Column(name = "end_date")
    private Date endDate; // ngày kêt thúc
    @Column(name = "progress", columnDefinition = "DECIMAL(5,2) COMMENT 'Tiến độ (%)'")
    private BigDecimal progress; // tiến độ công việc

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_user")
    private User assignee;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "project_id")
    private Project project;


}

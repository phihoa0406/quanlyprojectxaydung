package com.example.quanlyxaydung.entity;


import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.sql.Date;
import java.util.Set;

@Data
@Entity
@Table(name = "project")
public class Project {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_project")
    private int idProject; // id project
    @Column(name = "project_name")
    private String ProjectName ; //ten du an
    @Column(name = "location")
    private String Location; // địa điểm
    @Column(name = "start_date")
    private Date startDate; // ngày bat đầu
    @Column(name = "end_date")
    private Date endDate; // ngày kêt thúc
    @Column(name = "status")
    private boolean Status; // trang thai du an

    @Column(name = "budget", columnDefinition = "DECIMAL(15,2) COMMENT 'Ngân sách (VND)'")
    private BigDecimal budget;

    @ManyToMany(mappedBy = "projects", fetch = FetchType.LAZY)
    private Set<User> users; // Danh sách user tham gia dự án này
    @OneToMany(mappedBy = "project",
            cascade = {CascadeType.DETACH, CascadeType.MERGE, CascadeType.PERSIST, CascadeType.REFRESH},
            fetch = FetchType.LAZY)
    private Set<Phase> phases;
    @OneToMany(mappedBy = "project",
            cascade = {CascadeType.DETACH, CascadeType.MERGE, CascadeType.PERSIST, CascadeType.REFRESH},
            fetch = FetchType.LAZY)
    private Set<Task> tasks;
}

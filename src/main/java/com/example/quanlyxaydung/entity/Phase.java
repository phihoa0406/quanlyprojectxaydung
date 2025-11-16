package com.example.quanlyxaydung.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.sql.Date;
import java.util.Set;

@Data
@Entity
@Table(name = "Phase")
public class Phase {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_phase")
    private int idPhase; //id giai đoạn
    @Column(name = "phase_name")
    private String phaseName; // tên giai đoạn thi công
    @Column(name = "start_date")
    private Date startDate; // ngày bat đầu
    @Column(name = "end_date")
    private Date endDate; // ngày kêt thúc
    @Column(name = "status")
    private String Status; // trang thai

    // mappedBy trỏ đến tên biến ở bên User
    @ManyToMany(mappedBy = "Phase", fetch = FetchType.LAZY)
    private Set<User> users; // Danh sách user tham gia giai đoạn này

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "project_id")
    private Project project;

}

package com.example.quanlyxaydung.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity
@Table(name = "role")
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_role")
    private int idRole; // Mã quyền
    @Column(name = "name_role")
    private String nameRole; // Tên quyền

    @ManyToMany(mappedBy = "listRoles", fetch = FetchType.LAZY)
    private List<User> users; // Danh sách user có role này
}

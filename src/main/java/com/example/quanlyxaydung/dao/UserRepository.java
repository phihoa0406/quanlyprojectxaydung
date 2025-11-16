package com.example.quanlyxaydung.dao;

import com.example.quanlyxaydung.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource(excerptProjection = User.class, path = "users")
public interface UserRepository extends JpaRepository<User, Long> {
    public boolean existsByUsername(String username); //kiem tra ten ton tai
    public User findByUsername(String username);
    @Query(value = "SELECT * FROM user WHERE id_user = :id", nativeQuery = true)
    User findUserById(@Param("id") int id);
}

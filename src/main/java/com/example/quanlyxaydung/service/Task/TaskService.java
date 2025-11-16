package com.example.quanlyxaydung.service.Task;

import com.example.quanlyxaydung.entity.Task;

import java.util.List;

public interface TaskService {
    Task saveTask(Task task);            // Thêm mới hoặc cập nhật
    Task updateTask(int id, Task task);  // Sửa
    void deleteTask(int id);             // Xóa
    List<Task> getAllTasks();            // Lấy danh sách
    Task getTaskById(int id);            // Lấy 1 task theo id
}

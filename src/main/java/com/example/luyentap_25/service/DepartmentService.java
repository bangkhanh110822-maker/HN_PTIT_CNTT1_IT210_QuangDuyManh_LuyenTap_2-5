package com.example.luyentap_25.service;

import com.example.luyentap_25.model.Department;

import java.util.List;

public interface DepartmentService {
    List<Department> findAll();
    Department findById(Long id);
    Department save(Department department);
}


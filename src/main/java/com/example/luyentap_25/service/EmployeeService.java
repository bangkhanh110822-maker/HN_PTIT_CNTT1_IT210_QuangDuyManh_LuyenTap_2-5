package com.example.luyentap_25.service;

import com.example.luyentap_25.model.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface EmployeeService {
    Page<Employee> findAll(String keyword, Pageable pageable);
    Employee findById(Long id);
    Employee save(Employee employee, MultipartFile avatarFile) throws IOException;
    void deleteById(Long id);
}


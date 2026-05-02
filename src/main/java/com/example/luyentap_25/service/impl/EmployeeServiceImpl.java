package com.example.luyentap_25.service.impl;

import com.example.luyentap_25.model.Employee;
import com.example.luyentap_25.repository.EmployeeRepository;
import com.example.luyentap_25.service.EmployeeService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    private final Path uploadDir;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository, @Value("${file.upload-dir:src/main/resources/static/uploads}") String uploadDir) throws IOException {
        this.employeeRepository = employeeRepository;
        this.uploadDir = Paths.get(uploadDir);
        if (!Files.exists(this.uploadDir)) {
            Files.createDirectories(this.uploadDir);
        }
    }

    @Override
    public Page<Employee> findAll(String keyword, Pageable pageable) {
        if (keyword == null || keyword.isBlank()) {
            return employeeRepository.findAll(pageable);
        }
        return employeeRepository.findByNameContainingIgnoreCase(keyword, pageable);
    }

    @Override
    public Employee findById(Long id) {
        return employeeRepository.findById(id).orElse(null);
    }

    @Override
    public Employee save(Employee employee, MultipartFile avatarFile) throws IOException {
        if (avatarFile != null && !avatarFile.isEmpty()) {
            String ext = "";
            String original = avatarFile.getOriginalFilename();
            if (original != null && original.contains(".")) {
                ext = original.substring(original.lastIndexOf('.'));
            }
            String filename = UUID.randomUUID().toString() + ext;
            Path target = uploadDir.resolve(filename);
            avatarFile.transferTo(target.toFile());
            String webPath = "/uploads/" + filename;
            employee.setAvatar(webPath);
        }
        return employeeRepository.save(employee);
    }

    @Override
    public void deleteById(Long id) {
        employeeRepository.deleteById(id);
    }
}


package com.example.luyentap_25.config;

import com.example.luyentap_25.model.Department;
import com.example.luyentap_25.model.Employee;
import com.example.luyentap_25.repository.DepartmentRepository;
import com.example.luyentap_25.repository.EmployeeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private final DepartmentRepository departmentRepository;
    private final EmployeeRepository employeeRepository;

    public DataSeeder(DepartmentRepository departmentRepository, EmployeeRepository employeeRepository) {
        this.departmentRepository = departmentRepository;
        this.employeeRepository = employeeRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (departmentRepository.count() == 0) {
            Department d1 = new Department("HR", "Hanoi");
            Department d2 = new Department("IT", "HCM");
            Department d3 = new Department("Sales", "Da Nang");
            departmentRepository.save(d1);
            departmentRepository.save(d2);
            departmentRepository.save(d3);

            employeeRepository.save(new Employee("Nguyen Van A", 30, d1));
            employeeRepository.save(new Employee("Tran Thi B", 25, d2));
            employeeRepository.save(new Employee("Le Van C", 28, d2));
            employeeRepository.save(new Employee("Pham Thi D", 35, d3));
            employeeRepository.save(new Employee("Hoang E", 40, d1));
        }
    }
}


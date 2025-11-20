package com.collegeconnect.config;

import com.collegeconnect.model.Department;
import com.collegeconnect.model.Role;
import com.collegeconnect.model.RoleName;
import com.collegeconnect.repository.DepartmentRepository;
import com.collegeconnect.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final DepartmentRepository departmentRepository;

    @Override
    public void run(String... args) {
        // Initialize roles if not exist
        for (RoleName roleName : RoleName.values()) {
            if (roleRepository.findByName(roleName).isEmpty()) {
                Role role = Role.builder()
                        .name(roleName)
                        .build();
                roleRepository.save(role);
                System.out.println("Created role: " + roleName);
            }
        }

        // Initialize sample departments if not exist
        createDepartmentIfNotExists("CSE", "Computer Science and Engineering");
        createDepartmentIfNotExists("ECE", "Electronics and Communication Engineering");
        createDepartmentIfNotExists("MECH", "Mechanical Engineering");
        createDepartmentIfNotExists("CIVIL", "Civil Engineering");
        createDepartmentIfNotExists("EEE", "Electrical and Electronics Engineering");
    }

    private void createDepartmentIfNotExists(String code, String name) {
        if (departmentRepository.findByCode(code).isEmpty()) {
            Department dept = Department.builder()
                    .code(code)
                    .name(name)
                    .build();
            departmentRepository.save(dept);
            System.out.println("Created department: " + code);
        }
    }
}
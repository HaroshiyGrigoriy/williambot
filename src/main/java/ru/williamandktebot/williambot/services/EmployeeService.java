package ru.williamandktebot.williambot.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.williamandktebot.williambot.model.Employee;
import ru.williamandktebot.williambot.repository.EmployeesRepository;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EmployeeService {
    private final EmployeesRepository employeesRepository;

    public Optional<Employee> findByTgId(Long tgId) {
        return employeesRepository.findByTgId(tgId);
    }
    public Employee registerEmployee(Long tgId, String name) {
        Employee employee = Employee.builder()
                .userId(tgId)
                .name(name)
                .build();
        return employeesRepository.save(employee);
    }
}

package ru.williamandktebot.williambot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.williamandktebot.williambot.model.Employee;

import java.util.Optional;

public interface EmployeesRepository extends JpaRepository<Employee, Long> {
    Optional<Employee> findByTgId(Long tgId);
}

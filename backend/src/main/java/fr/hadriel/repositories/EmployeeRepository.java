package fr.hadriel.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import fr.hadriel.model.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    @Query("""
        select e
        from Employee e
        where not exists (
            select 1
            from Assignment a
            where a.assignee = e
            and a.endDate is null
        )
    """)
     List<Employee> findIdleEmployees();
}
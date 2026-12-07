
package com.example.employeemanagement.service;

import java.math.BigDecimal;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import com.example.employeemanagement.entity.Address;
import com.example.employeemanagement.entity.Employee;
import com.example.employeemanagement.repository.EmployeeRepository;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest //loads the spring application context
@ActiveProfiles("dev") //activates your test profile
class EmployeeServiceTest {

    @Autowired	// Injects the actual Spring-managed beans
    private EmployeeService employeeService;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Test //Identifies a JUNIT test method
    void testTransactionRollback() {

        // Create test employee
        Employee employee = new Employee();

        String email = "rollback-" + UUID.randomUUID()
                + "@example.com";

        employee.setFirstName("Test");
        employee.setLastName("Employee");
        employee.setEmail(email);
        employee.setDepartment("IT");
        employee.setSalary(new BigDecimal("75000"));

        // Execute service method and expect exception
        assertThrows(RuntimeException.class, () ->
            employeeService.testTransactionRollback(employee)
        );

        // Verify employee was not saved
        assertThat(employeeRepository.findByEmail(email))
                .isEmpty();
    }
    @Test
    @Transactional
    void testAddressCannotBeSharedByTwoEmployees() {

        Address address = new Address();
        address.setStreet("100 Test Street");
        address.setCity("Calgary");
        address.setState("Alberta");
        address.setPostalCode("T2P 1A1");

        Employee employee1 = new Employee();
        employee1.setFirstName("Test");
        employee1.setLastName("Employee1");
        employee1.setEmail("test.employee1@example.com");
        employee1.setDepartment("IT");
        employee1.setSalary(new BigDecimal("70000"));
        employee1.setAddress(address);

        employeeRepository.saveAndFlush(employee1);

        Employee employee2 = new Employee();
        employee2.setFirstName("Test");
        employee2.setLastName("Employee2");
        employee2.setEmail("test.employee2@example.com");
        employee2.setDepartment("HR");
        employee2.setSalary(new BigDecimal("65000"));
        employee2.setAddress(address);

        assertThrows(Exception.class, () -> {
            employeeRepository.saveAndFlush(employee2);
        });
    }
    
    @Test
    void testTransactionCommit() {

        Employee employee = new Employee();

        String email = "commit-" + UUID.randomUUID() + "@example.com";

        employee.setFirstName("Commit");
        employee.setLastName("Test");
        employee.setEmail(email);
        employee.setDepartment("IT");
        employee.setSalary(new BigDecimal("80000"));

        Employee savedEmployee =
                employeeService.testTransactionCommit(employee);

        assertThat(savedEmployee.getId()).isNotNull();

        assertThat(employeeRepository.findByEmail(email)).isPresent();
    }
}

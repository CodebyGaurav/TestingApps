package com.codebygaurav.TestingApps.controllers;


import com.codebygaurav.TestingApps.TestContainerConfiguration;
import com.codebygaurav.TestingApps.dto.EmployeeDto;
import com.codebygaurav.TestingApps.entities.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.AutoConfigureWebTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.reactive.server.WebTestClient;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureWebTestClient(timeout = "100000")
@Import(TestContainerConfiguration.class)
public class AbstractIntegrationTest {


    @Autowired
    WebTestClient webTestClient;

    Employee testEmployee = Employee.builder()
            .name("gaurav")
                .email("gaurav@gmail.com")
                .salary(200L)
                .build();

    EmployeeDto testEmployeeDto = EmployeeDto.builder()
            .name("gaurav")
                .email("gaurav@gmail.com")
                .salary(200L)
                .build();
}

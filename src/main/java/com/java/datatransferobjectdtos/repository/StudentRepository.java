package com.java.datatransferobjectdtos.repository;

import com.java.datatransferobjectdtos.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student,Long> {
}

package org.example.basicsboot;

import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentReository extends JpaRepository<Student, Integer> {
}

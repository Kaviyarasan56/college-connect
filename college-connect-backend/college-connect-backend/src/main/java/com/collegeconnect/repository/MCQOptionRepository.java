package com.collegeconnect.repository;

import com.collegeconnect.model.MCQOption;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MCQOptionRepository extends JpaRepository<MCQOption, Long> {
}

package com.example.smart_recruitment.repository;

import com.example.smart_recruitment.entity.Recruiter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface RecruiterRepository extends JpaRepository<Recruiter, Long> {

    boolean existsByEmail(String email);
    Optional<Recruiter> findByEmail(String email);

}

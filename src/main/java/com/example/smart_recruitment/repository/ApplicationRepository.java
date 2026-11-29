
package com.example.smart_recruitment.repository;

import com.example.smart_recruitment.entity.Application;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ApplicationRepository
        extends JpaRepository<Application, Long> {

    boolean existsByCandidate_IdAndJob_Id(Long candidateId, Long jobId);
    List<Application> findByCandidate_Id(Long candidateId);

    List<Application> findByJob_Id(Long jobId);

}

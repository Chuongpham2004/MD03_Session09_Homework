package org.example.md03_session09_homework.repositories;

import org.example.md03_session09_homework.models.Candidate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ICandidateRepository extends JpaRepository<Candidate,Long> {
}

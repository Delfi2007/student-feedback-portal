package com.student.feedback;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FeedbackRepository extends JpaRepository<Feedback, Long> {
    // That's it! This interface now has methods like save(), findAll(), findById(), etc.
    // Spring Data JPA provides the implementation automatically.
}
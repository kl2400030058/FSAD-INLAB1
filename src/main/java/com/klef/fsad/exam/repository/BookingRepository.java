package com.klef.fsad.exam.repository;

import com.klef.fsad.exam.model.BookingClass;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookingRepository extends JpaRepository<BookingClass, Long> {

    Optional<BookingClass> findByStudentId(String studentId);

    List<BookingClass> findByStatus(String status);

    List<BookingClass> findByExamName(String examName);

    boolean existsByStudentId(String studentId);
}

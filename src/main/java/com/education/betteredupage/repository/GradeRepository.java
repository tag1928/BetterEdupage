package com.education.betteredupage.repository;

import com.education.betteredupage.entity.Grade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface GradeRepository extends JpaRepository<Grade, Long>
{
	@Query("select g from grade g where g.student.ID = :studentId order by g.createdAt asc")
	List<Grade> findByStudentIdOrderByCreatedAtAsc(@Param("studentId") UUID studentId);

	@Query("select count(g) from grade g where g.assignment.ID = :assignmentId")
	long countByAssignmentId(@Param("assignmentId") UUID assignmentId);
}

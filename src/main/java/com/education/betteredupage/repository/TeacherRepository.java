package com.education.betteredupage.repository;

import com.education.betteredupage.entity.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface TeacherRepository extends JpaRepository<Teacher, UUID>
{
	Optional<Teacher> findByUsername(String username);
	Optional<Teacher> findByEmail(String email);
	java.util.List<Teacher> findByActiveOrderByIDAsc(boolean active);
}

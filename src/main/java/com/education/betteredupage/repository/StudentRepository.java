package com.education.betteredupage.repository;

import com.education.betteredupage.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface StudentRepository extends JpaRepository<Student, UUID>
{
	Optional<Student> findByUsername(String username);
	Optional<Student> findByEmail(String email);
	List<Student> findByClassRoom_IDAndActiveTrueOrderByIDAsc(String classRoomId);
	List<Student> findByActiveOrderByIDAsc(boolean active);
	List<Student> findByNameContainingIgnoreCaseAndSurnameContainingIgnoreCaseAndClassRoom_IDContainingIgnoreCaseAndActiveTrueOrderByIDAsc(
		String name,
		String surname,
		String classRoomId
	);
}
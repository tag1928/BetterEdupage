package com.education.betteredupage.repository;

import com.education.betteredupage.entity.SchoolDirector;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface SchoolDirectorRepository extends JpaRepository<SchoolDirector, UUID>
{
	Optional<SchoolDirector> findByUsername(String username);
	Optional<SchoolDirector> findByEmail(String email);
	List<SchoolDirector> findByActiveOrderByIDAsc(boolean active);
}

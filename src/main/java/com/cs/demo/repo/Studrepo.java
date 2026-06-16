package com.cs.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.cs.demo.modul.SStud;

@Repository
public interface Studrepo extends JpaRepository<SStud, Integer> {
	@Query(value = "SELECT COUNT(*) FROM Stud", nativeQuery = true)
	Long getTotalStud();

	
	@Query(value = "SELECT Max(*) FROM Stud", nativeQuery = true)
	Long MaxStud();
	
}

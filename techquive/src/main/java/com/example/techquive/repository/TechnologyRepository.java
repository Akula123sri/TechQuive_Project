package com.example.techquive.repository;


	import org.springframework.data.jpa.repository.JpaRepository;

import com.example.techquive.model.Technology;

	public interface TechnologyRepository extends JpaRepository<Technology, Long> { 

}

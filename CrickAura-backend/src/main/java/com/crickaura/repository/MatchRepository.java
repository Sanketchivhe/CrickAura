package com.crickaura.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crickaura.model.MatchEntity;

public interface MatchRepository extends JpaRepository<MatchEntity, Long>{

}

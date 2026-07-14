package com.anu.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.anu.entity.IPLTeam;

public interface IPLTeamRepository extends JpaRepository<IPLTeam, Integer> {

}

package com.anu.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.anu.entity.IPLPlayer;

public interface IPLPlayerRepository extends JpaRepository<IPLPlayer, Integer> {

}

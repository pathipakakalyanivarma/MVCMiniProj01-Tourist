package com.main.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.main.entity.TouristEntity;

public interface ITouristRepository extends JpaRepository<TouristEntity, Integer> {

}

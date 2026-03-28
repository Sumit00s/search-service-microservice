package com.example.demo.repository;

import com.example.demo.entity.Train;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SearchRepository extends JpaRepository<Train, Long> {

    List<Train> findBySourceAndDestination(String source, String destination);

    Train findByTrainNumber(String trainNumber);
}
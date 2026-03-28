package com.example.demo.service;

import com.example.demo.entity.Train;
import com.example.demo.repository.SearchRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SearchService {

    @Autowired
    private SearchRepository searchRepository;

    public List<Train> searchTrains(String source, String destination) {
        List<Train> trains = searchRepository.findBySourceAndDestination(source, destination);
        if (trains.isEmpty()) {
            return null;
        }
        return trains;
    }

    public Train searchByTrainNumber(String trainNumber) {
        Train train = searchRepository.findByTrainNumber(trainNumber);
        if (train == null) {
            return null;
        }
        return train;
    }
}
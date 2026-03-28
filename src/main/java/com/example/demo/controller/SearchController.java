package com.example.demo.controller;

import com.example.demo.entity.Train;
import com.example.demo.service.SearchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/search")
public class SearchController {

    @Autowired
    private SearchService searchService;

    @GetMapping("/trains")
    public List<Train> searchTrains(
            @RequestParam String source,
            @RequestParam String destination) {
        return searchService.searchTrains(source, destination);
    }

    @GetMapping("/train/{trainNumber}")
    public Train searchByTrainNumber(@PathVariable String trainNumber) {
        return searchService.searchByTrainNumber(trainNumber);
    }
}
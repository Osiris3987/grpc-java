package org.example.grpcclient.controller;

import lombok.RequiredArgsConstructor;
import org.example.grpcclient.service.ScoreCalculatorService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class ScoreCalculatorController {
    private final ScoreCalculatorService scoreCalculatorService;


    @GetMapping("/{id}")
    public Integer calculateCityScore(@PathVariable Integer id) {
        return scoreCalculatorService.getCityScore(id);
    }
}

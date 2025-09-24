package com.example.dating_app.controller;

import com.example.dating_app.response.MatchResponse;
import com.example.dating_app.service.MatchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/matches")
@CrossOrigin(origins = "http://localhost:9000")
public class MatchController {

    @Autowired
    private MatchService matchService;

    @GetMapping("/{userId}")
    public ResponseEntity<List<MatchResponse>> getMatches(@PathVariable Long userId) {
        return ResponseEntity.ok(matchService.findMatches(userId));
    }
}

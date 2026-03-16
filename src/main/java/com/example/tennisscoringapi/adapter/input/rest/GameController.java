package com.example.tennisscoringapi.adapter.input.rest;

import com.example.tennisscoringapi.adapter.input.rest.dto.GameRequest;
import com.example.tennisscoringapi.adapter.input.rest.dto.GameResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class GameController {

    public final GameAdapter gameService;

    @PostMapping("/game")
    public ResponseEntity<GameResponse> gameScore(@RequestBody GameRequest gameRequest) {
        return ResponseEntity.ok(gameService.gameScoreSequence(gameRequest));
    }
}

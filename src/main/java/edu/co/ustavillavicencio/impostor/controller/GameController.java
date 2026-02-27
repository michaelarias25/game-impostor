package edu.co.ustavillavicencio.impostor.controller;

import edu.co.ustavillavicencio.impostor.dto.request.CastVoteRequest;
import edu.co.ustavillavicencio.impostor.dto.response.*;
import edu.co.ustavillavicencio.impostor.service.GameService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/rooms")
@RequiredArgsConstructor
public class GameController {

    private final GameService gameService;

    @PostMapping("/{code}/start")
    public GameStartedResponse startGame(
            @PathVariable String code,
            @RequestParam UUID hostPlayerId) {
        return gameService.startGame(code, hostPlayerId);
    }

    @GetMapping("/{code}/me")
    public MyRoleResponse getMyRole(
            @PathVariable String code,
            @RequestParam UUID playerId) {
        return gameService.getMyRole(code, playerId);
    }

    @PostMapping("/{code}/votes")
    public VoteRegisteredResponse castVote(
            @PathVariable String code,
            @RequestParam UUID voterId,
            @Valid @RequestBody CastVoteRequest request) {
        return gameService.castVote(code, voterId, request);
    }

    @PostMapping("/{code}/round/close")
    public RoundResultResponse closeRound(
            @PathVariable String code,
            @RequestParam UUID hostPlayerId) {
        return gameService.closeRound(code, hostPlayerId);
    }
}

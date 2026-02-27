package edu.co.ustavillavicencio.impostor.service;

import edu.co.ustavillavicencio.impostor.dto.request.CastVoteRequest;
import edu.co.ustavillavicencio.impostor.dto.response.*;

import java.util.UUID;

public interface GameService {
    GameStartedResponse startGame(String code, UUID hostPlayerId);
    MyRoleResponse getMyRole(String code, UUID playerId);
    VoteRegisteredResponse castVote(String code, UUID voterId, CastVoteRequest request);
    RoundResultResponse closeRound(String code, UUID hostPlayerId);
}

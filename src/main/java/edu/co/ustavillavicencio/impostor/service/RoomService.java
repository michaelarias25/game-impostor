package edu.co.ustavillavicencio.impostor.service;

import edu.co.ustavillavicencio.impostor.dto.request.CreateRoomRequest;
import edu.co.ustavillavicencio.impostor.dto.request.JoinRoomRequest;
import edu.co.ustavillavicencio.impostor.dto.response.PlayerJoinedResponse;
import edu.co.ustavillavicencio.impostor.dto.response.RoomCreatedResponse;
import edu.co.ustavillavicencio.impostor.dto.response.RoomDetailResponse;

public interface RoomService {
    RoomCreatedResponse createRoom(CreateRoomRequest request);
    PlayerJoinedResponse joinRoom(String code, JoinRoomRequest request);
    RoomDetailResponse getRoomByCode(String code);
}

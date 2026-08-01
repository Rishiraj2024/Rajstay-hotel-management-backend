package com.luxurystay.hotel.service;

import com.luxurystay.hotel.dto.PasswordChangeDTO;
import com.luxurystay.hotel.dto.UserDTO;

import java.util.List;
import java.util.UUID;

public interface UserService {
    UserDTO getUserById(UUID id);
    UserDTO getUserByEmail(String email);
    List<UserDTO> getAllUsers();
    List<UserDTO> getUsersByRole(String roleName);
    UserDTO updateUserProfile(UUID id, UserDTO userDTO);
    void changePassword(UUID userId, PasswordChangeDTO passwordChangeDTO);
    UserDTO uploadProfileImage(UUID userId, String imagePath);
    void deleteUser(UUID id);
}

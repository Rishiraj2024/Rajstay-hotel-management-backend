package com.luxurystay.hotel.service.impl;

import com.luxurystay.hotel.dto.RoomDTO;
import com.luxurystay.hotel.dto.RoomSearchDTO;
import com.luxurystay.hotel.entity.*;
import com.luxurystay.hotel.exception.ResourceNotFoundException;
import com.luxurystay.hotel.repository.AmenityRepository;
import com.luxurystay.hotel.repository.RoomImageRepository;
import com.luxurystay.hotel.repository.RoomRepository;
import com.luxurystay.hotel.service.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class RoomServiceImpl implements RoomService {

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private AmenityRepository amenityRepository;

    @Autowired
    private RoomImageRepository roomImageRepository;

    @Override
    public List<RoomDTO> getAllRooms() {
        return roomRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<RoomDTO> getFeaturedRooms() {
        return roomRepository.findAll().stream()
                .limit(6)
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public RoomDTO getRoomById(UUID id) {
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Room not found with id: " + id));
        return mapToDTO(room);
    }

    @Override
    public Page<RoomDTO> searchRooms(RoomSearchDTO searchDTO) {
        Sort sort = Sort.by("pricePerNight").ascending();
        if ("price_desc".equalsIgnoreCase(searchDTO.getSortBy())) {
            sort = Sort.by("pricePerNight").descending();
        }

        Pageable pageable = PageRequest.of(
                searchDTO.getPage() != null ? searchDTO.getPage() : 0,
                searchDTO.getSize() != null ? searchDTO.getSize() : 10,
                sort
        );

        List<Room> rooms = roomRepository.findAll();

        List<Room> filtered = rooms.stream().filter(r -> {
            if (searchDTO.getRoomType() != null && !searchDTO.getRoomType().isEmpty()) {
                if (!r.getRoomType().name().equalsIgnoreCase(searchDTO.getRoomType())) {
                    return false;
                }
            }
            if (searchDTO.getGuests() != null && r.getCapacity() < searchDTO.getGuests()) {
                return false;
            }
            if (searchDTO.getMinPrice() != null && r.getPricePerNight().compareTo(searchDTO.getMinPrice()) < 0) {
                return false;
            }
            if (searchDTO.getMaxPrice() != null && r.getPricePerNight().compareTo(searchDTO.getMaxPrice()) > 0) {
                return false;
            }
            return true;
        }).collect(Collectors.toList());

        int start = (int) pageable.getOffset();
        int end = Math.min((start + pageable.getPageSize()), filtered.size());

        List<RoomDTO> dtos = (start <= end && start < filtered.size())
                ? filtered.subList(start, end).stream().map(this::mapToDTO).collect(Collectors.toList())
                : Collections.emptyList();

        return new PageImpl<>(dtos, pageable, filtered.size());
    }

    @Override
    @Transactional
    public RoomDTO createRoom(RoomDTO roomDTO) {
        Room room = new Room();
        room.setRoomNumber(roomDTO.getRoomNumber());
        room.setTitle(roomDTO.getTitle());
        room.setRoomType(RoomType.valueOf(roomDTO.getRoomType().toUpperCase()));
        room.setPricePerNight(roomDTO.getBasePrice());
        room.setCapacity(roomDTO.getCapacity());
        room.setBedType(roomDTO.getBedType() != null ? roomDTO.getBedType() : "King Bed");
        room.setRoomSizeSqFt(roomDTO.getSizeSqFt() != null ? roomDTO.getSizeSqFt() : 350);
        room.setFloorNumber(1);
        room.setDescription(roomDTO.getDescription());
        room.setStatus(roomDTO.getRoomStatus() != null ? RoomStatus.valueOf(roomDTO.getRoomStatus().toUpperCase()) : RoomStatus.AVAILABLE);
        room.setHousekeepingStatus(HousekeepingStatus.CLEANED);

        if (roomDTO.getAmenities() != null && !roomDTO.getAmenities().isEmpty()) {
            Set<Amenity> amenitySet = new HashSet<>();
            for (String name : roomDTO.getAmenities()) {
                Amenity amenity = amenityRepository.findByName(name)
                        .orElseGet(() -> amenityRepository.save(new Amenity(name, "Amenity icon")));
                amenitySet.add(amenity);
            }
            room.setAmenities(amenitySet);
        }

        Room saved = roomRepository.save(room);

        if (roomDTO.getImages() != null && !roomDTO.getImages().isEmpty()) {
            List<RoomImage> roomImages = new ArrayList<>();
            boolean primary = true;
            for (String imgUrl : roomDTO.getImages()) {
                RoomImage ri = new RoomImage(saved, imgUrl, primary);
                primary = false;
                roomImages.add(ri);
            }
            roomImageRepository.saveAll(roomImages);
            saved.setImages(roomImages);
        }

        return mapToDTO(saved);
    }

    @Override
    @Transactional
    public RoomDTO updateRoom(UUID id, RoomDTO roomDTO) {
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Room not found with id: " + id));

        room.setRoomNumber(roomDTO.getRoomNumber());
        room.setTitle(roomDTO.getTitle());
        if (roomDTO.getRoomType() != null) {
            room.setRoomType(RoomType.valueOf(roomDTO.getRoomType().toUpperCase()));
        }
        if (roomDTO.getBasePrice() != null) {
            room.setPricePerNight(roomDTO.getBasePrice());
        }
        if (roomDTO.getCapacity() != null) {
            room.setCapacity(roomDTO.getCapacity());
        }
        room.setDescription(roomDTO.getDescription());
        if (roomDTO.getRoomStatus() != null) {
            room.setStatus(RoomStatus.valueOf(roomDTO.getRoomStatus().toUpperCase()));
        }

        return mapToDTO(roomRepository.save(room));
    }

    @Override
    @Transactional
    public void deleteRoom(UUID id) {
        if (!roomRepository.existsById(id)) {
            throw new ResourceNotFoundException("Room not found with id: " + id);
        }
        roomRepository.deleteById(id);
    }

    @Override
    @Transactional
    public RoomDTO updateRoomStatus(UUID id, String status) {
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Room not found with id: " + id));
        room.setStatus(RoomStatus.valueOf(status.toUpperCase()));
        return mapToDTO(roomRepository.save(room));
    }

    @Override
    @Transactional
    public RoomDTO updateHousekeepingStatus(UUID id, String housekeepingStatus) {
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Room not found with id: " + id));
        room.setHousekeepingStatus(HousekeepingStatus.valueOf(housekeepingStatus.toUpperCase()));
        return mapToDTO(roomRepository.save(room));
    }

    @Override
    @Transactional
    public RoomDTO addRoomImages(UUID roomId, List<String> imagePaths) {
        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new ResourceNotFoundException("Room not found with id: " + roomId));

        List<RoomImage> images = new ArrayList<>();
        boolean primary = room.getImages() == null || room.getImages().isEmpty();
        for (String path : imagePaths) {
            RoomImage ri = new RoomImage(room, path, primary);
            primary = false;
            images.add(ri);
        }
        roomImageRepository.saveAll(images);
        room.getImages().addAll(images);
        return mapToDTO(roomRepository.save(room));
    }

    private RoomDTO mapToDTO(Room room) {
        RoomDTO dto = new RoomDTO();
        dto.setId(room.getId());
        dto.setRoomNumber(room.getRoomNumber());
        dto.setTitle(room.getTitle());
        dto.setRoomType(room.getRoomType() != null ? room.getRoomType().name() : null);
        dto.setBasePrice(room.getPricePerNight());
        dto.setCapacity(room.getCapacity());
        dto.setSizeSqFt(room.getRoomSizeSqFt());
        dto.setBedType(room.getBedType());
        dto.setDescription(room.getDescription());
        dto.setRoomStatus(room.getStatus() != null ? room.getStatus().name() : null);
        dto.setHousekeepingStatus(room.getHousekeepingStatus() != null ? room.getHousekeepingStatus().name() : null);
        dto.setFeatured(true);
        dto.setRating(4.8);
        dto.setReviewCount(12);

        if (room.getAmenities() != null) {
            dto.setAmenities(room.getAmenities().stream().map(Amenity::getName).collect(Collectors.toList()));
        }
        if (room.getImages() != null) {
            dto.setImages(room.getImages().stream().map(RoomImage::getImageUrl).collect(Collectors.toList()));
        }

        return dto;
    }
}

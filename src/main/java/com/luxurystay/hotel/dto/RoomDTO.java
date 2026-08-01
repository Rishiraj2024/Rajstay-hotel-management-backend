package com.luxurystay.hotel.dto;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public class RoomDTO {

    private UUID id;
    private String roomNumber;
    private String title;
    private String roomType; // SINGLE, DOUBLE, LUXURY, SUITE, EXECUTIVE, FAMILY, PRESIDENTIAL_SUITE
    private BigDecimal basePrice;
    private Integer capacity;
    private Integer sizeSqFt;
    private String bedType;
    private String description;
    private String roomStatus; // AVAILABLE, OCCUPIED, MAINTENANCE, RESERVED
    private String housekeepingStatus; // CLEAN, DIRTY, IN_PROGRESS, INSPECTION
    private Boolean featured;
    private Double rating;
    private Integer reviewCount;
    private List<String> amenities;
    private List<String> images;

    public RoomDTO() {}

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public BigDecimal getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(BigDecimal basePrice) {
        this.basePrice = basePrice;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public Integer getSizeSqFt() {
        return sizeSqFt;
    }

    public void setSizeSqFt(Integer sizeSqFt) {
        this.sizeSqFt = sizeSqFt;
    }

    public String getBedType() {
        return bedType;
    }

    public void setBedType(String bedType) {
        this.bedType = bedType;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getRoomStatus() {
        return roomStatus;
    }

    public void setRoomStatus(String roomStatus) {
        this.roomStatus = roomStatus;
    }

    public String getHousekeepingStatus() {
        return housekeepingStatus;
    }

    public void setHousekeepingStatus(String housekeepingStatus) {
        this.housekeepingStatus = housekeepingStatus;
    }

    public Boolean getFeatured() {
        return featured;
    }

    public void setFeatured(Boolean featured) {
        this.featured = featured;
    }

    public Double getRating() {
        return rating;
    }

    public void setRating(Double rating) {
        this.rating = rating;
    }

    public Integer getReviewCount() {
        return reviewCount;
    }

    public void setReviewCount(Integer reviewCount) {
        this.reviewCount = reviewCount;
    }

    public List<String> getAmenities() {
        return amenities;
    }

    public void setAmenities(List<String> amenities) {
        this.amenities = amenities;
    }

    public List<String> getImages() {
        return images;
    }

    public void setImages(List<String> images) {
        this.images = images;
    }
}

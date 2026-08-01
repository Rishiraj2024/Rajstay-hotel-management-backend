package com.luxurystay.hotel.service.impl;

import com.luxurystay.hotel.dto.CouponDTO;
import com.luxurystay.hotel.entity.Coupon;
import com.luxurystay.hotel.entity.DiscountType;
import com.luxurystay.hotel.exception.BadRequestException;
import com.luxurystay.hotel.exception.ResourceNotFoundException;
import com.luxurystay.hotel.repository.CouponRepository;
import com.luxurystay.hotel.service.CouponService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CouponServiceImpl implements CouponService {

    @Autowired
    private CouponRepository couponRepository;

    @Override
    public List<CouponDTO> getAllCoupons() {
        return couponRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public CouponDTO getCouponByCode(String code) {
        Coupon coupon = couponRepository.findByCode(code.toUpperCase())
                .orElseThrow(() -> new ResourceNotFoundException("Coupon not found with code: " + code));
        return mapToDTO(coupon);
    }

    @Override
    @Transactional
    public CouponDTO createCoupon(CouponDTO couponDTO) {
        if (couponRepository.findByCode(couponDTO.getCode().toUpperCase()).isPresent()) {
            throw new BadRequestException("Coupon code already exists!");
        }

        Coupon coupon = new Coupon();
        coupon.setCode(couponDTO.getCode().toUpperCase());
        coupon.setDiscountType(DiscountType.valueOf(couponDTO.getDiscountType().toUpperCase()));
        coupon.setDiscountValue(couponDTO.getDiscountValue());
        coupon.setMinBookingAmount(couponDTO.getMinBookingAmount());
        coupon.setMaxDiscountAmount(couponDTO.getMaxDiscountAmount());

        if (couponDTO.getValidFrom() != null) {
            coupon.setValidFrom(couponDTO.getValidFrom().atStartOfDay().atOffset(ZoneOffset.UTC));
        } else {
            coupon.setValidFrom(OffsetDateTime.now(ZoneOffset.UTC));
        }

        if (couponDTO.getValidUntil() != null) {
            coupon.setValidUntil(couponDTO.getValidUntil().atTime(23, 59, 59).atOffset(ZoneOffset.UTC));
        } else {
            coupon.setValidUntil(OffsetDateTime.now(ZoneOffset.UTC).plusDays(30));
        }

        coupon.setIsActive(couponDTO.getActive() != null ? couponDTO.getActive() : true);

        return mapToDTO(couponRepository.save(coupon));
    }

    @Override
    @Transactional
    public CouponDTO updateCoupon(Integer id, CouponDTO couponDTO) {
        Coupon coupon = couponRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Coupon not found with id: " + id));

        coupon.setCode(couponDTO.getCode().toUpperCase());
        coupon.setDiscountType(DiscountType.valueOf(couponDTO.getDiscountType().toUpperCase()));
        coupon.setDiscountValue(couponDTO.getDiscountValue());
        coupon.setMinBookingAmount(couponDTO.getMinBookingAmount());
        coupon.setMaxDiscountAmount(couponDTO.getMaxDiscountAmount());

        if (couponDTO.getValidFrom() != null) {
            coupon.setValidFrom(couponDTO.getValidFrom().atStartOfDay().atOffset(ZoneOffset.UTC));
        }
        if (couponDTO.getValidUntil() != null) {
            coupon.setValidUntil(couponDTO.getValidUntil().atTime(23, 59, 59).atOffset(ZoneOffset.UTC));
        }
        if (couponDTO.getActive() != null) {
            coupon.setIsActive(couponDTO.getActive());
        }

        return mapToDTO(couponRepository.save(coupon));
    }

    @Override
    @Transactional
    public void deleteCoupon(Integer id) {
        if (!couponRepository.existsById(id)) {
            throw new ResourceNotFoundException("Coupon not found with id: " + id);
        }
        couponRepository.deleteById(id);
    }

    private CouponDTO mapToDTO(Coupon coupon) {
        CouponDTO dto = new CouponDTO();
        dto.setId(coupon.getId());
        dto.setCode(coupon.getCode());
        dto.setDiscountType(coupon.getDiscountType() != null ? coupon.getDiscountType().name() : null);
        dto.setDiscountValue(coupon.getDiscountValue());
        dto.setMinBookingAmount(coupon.getMinBookingAmount());
        dto.setMaxDiscountAmount(coupon.getMaxDiscountAmount());
        dto.setValidFrom(coupon.getValidFrom() != null ? coupon.getValidFrom().toLocalDate() : null);
        dto.setValidUntil(coupon.getValidUntil() != null ? coupon.getValidUntil().toLocalDate() : null);
        dto.setActive(coupon.getIsActive());
        return dto;
    }
}

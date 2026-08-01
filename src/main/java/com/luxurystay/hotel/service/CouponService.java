package com.luxurystay.hotel.service;

import com.luxurystay.hotel.dto.CouponDTO;

import java.util.List;

public interface CouponService {
    List<CouponDTO> getAllCoupons();
    CouponDTO getCouponByCode(String code);
    CouponDTO createCoupon(CouponDTO couponDTO);
    CouponDTO updateCoupon(Integer id, CouponDTO couponDTO);
    void deleteCoupon(Integer id);
}

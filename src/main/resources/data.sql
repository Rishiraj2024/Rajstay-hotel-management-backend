-- ===================================================================
-- LuxuryStay Hotel Management System - Seed Data Script
-- ===================================================================

-- Insert Roles
INSERT INTO roles (id, name) VALUES 
(1, 'ROLE_CUSTOMER'),
(2, 'ROLE_STAFF'),
(3, 'ROLE_ADMIN')
ON CONFLICT (id) DO NOTHING;

-- Insert Amenities
INSERT INTO amenities (id, name, icon_class, description) VALUES
(1, 'High-Speed Wi-Fi', 'FaWifi', 'Complimentary 1Gbps fiber optic internet'),
(2, 'Air Conditioning', 'FaSnowflake', 'Individual climate control system'),
(3, 'King Size Bed', 'FaBed', 'Premium orthopedic pillowtop mattress'),
(4, 'Ocean View', 'FaWater', 'Panoramic floor-to-ceiling balcony sea view'),
(5, 'Jacuzzi & Spa Bath', 'FaHotTub', 'Private hydrotherapy whirlpool bathtub'),
(6, 'Smart HDTV', 'FaTv', '65-inch 4K OLED Smart TV with Netflix & HBO'),
(7, 'Gourmet Minibar', 'FaWineGlass', 'Stocked premium beverages and artisanal snacks'),
(8, 'Complimentary Breakfast', 'FaUtensils', 'Daily gourmet buffet and room service breakfast'),
(9, '24/7 Room Service', 'FaConciergeBell', 'Personal butler and round-the-clock dining'),
(10, 'Personal Safe', 'FaKey', 'Digital biometric in-room safe box')
ON CONFLICT (id) DO NOTHING;

-- Insert Default Users (Password: password123)
-- BCrypt Hash for 'password123': $2a$10$8.UnVuG9HHgffUDAlk8qfOuVGkqRzgVym50CR072ScF.4u6o6zFzS
INSERT INTO users (id, first_name, last_name, email, password, phone, address, profile_image, is_active, role_id) VALUES
('a0000000-0000-0000-0000-000000000001', 'System', 'Admin', 'admin@luxurystay.com', '$2a$10$8.UnVuG9HHgffUDAlk8qfOuVGkqRzgVym50CR072ScF.4u6o6zFzS', '+1-800-555-0199', '100 Luxury Boulevard, Penthouse Suite, Miami FL', 'https://images.unsplash.com/photo-1534528741775-53994a69daeb?w=500', TRUE, 3),
('a0000000-0000-0000-0000-000000000002', 'Sarah', 'Jenkins', 'staff@luxurystay.com', '$2a$10$8.UnVuG9HHgffUDAlk8qfOuVGkqRzgVym50CR072ScF.4u6o6zFzS', '+1-800-555-0188', '250 Ocean Avenue, Miami FL', 'https://images.unsplash.com/photo-1573496359142-b8d87734a5a2?w=500', TRUE, 2),
('a0000000-0000-0000-0000-000000000003', 'Alexander', 'Wright', 'customer@luxurystay.com', '$2a$10$8.UnVuG9HHgffUDAlk8qfOuVGkqRzgVym50CR072ScF.4u6o6zFzS', '+1-800-555-0177', '742 Evergreen Terrace, Springfield', 'https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?w=500', TRUE, 1)
ON CONFLICT (email) DO NOTHING;

-- Insert Luxury Hotel Rooms
INSERT INTO rooms (id, room_number, room_type, title, description, price_per_night, capacity, bed_type, room_size_sqft, floor_number, status, housekeeping_status) VALUES
('b0000000-0000-0000-0000-000000000101', '101', 'SINGLE', 'Deluxe Solo Retreat', 'Cozy modern single sanctuary tailored for business travelers and solo explorers with ergonomic workstation.', 149.00, 1, 'Queen Size Bed', 350, 1, 'AVAILABLE', 'CLEANED'),
('b0000000-0000-0000-0000-000000000102', '102', 'DOUBLE', 'Grand Double Haven', 'Spacious double room featuring dual plush bedding, city skyline views, and marble bathroom.', 229.00, 2, '2 Double Beds', 480, 1, 'AVAILABLE', 'CLEANED'),
('b0000000-0000-0000-0000-000000000201', '201', 'LUXURY', 'Oceanfront Luxury Suite', 'Opulent luxury quarters overlooking coastal waves with private balcony jacuzzi and premium champagne service.', 399.00, 2, 'King Size Bed', 650, 2, 'AVAILABLE', 'CLEANED'),
('b0000000-0000-0000-0000-000000000301', '301', 'SUITE', 'Royal Horizon Suite', 'Grand suite with separate living parlor, dining area, walk-in closet, and panoramic ocean vistas.', 599.00, 3, 'King Size Bed + Sofa Bed', 850, 3, 'AVAILABLE', 'CLEANED'),
('b0000000-0000-0000-0000-000000000401', '401', 'EXECUTIVE', 'Executive Business Suite', 'Designed for corporate leaders with private meeting lounge, high-speed fiber internet, and executive lounge access.', 450.00, 2, 'King Size Bed', 700, 4, 'AVAILABLE', 'CLEANED'),
('b0000000-0000-0000-0000-000000000501', '501', 'FAMILY', 'Grand Family Villa Suite', 'Expansive 2-bedroom family sanctuary equipped with dual en-suite baths, entertainment hub, and kitchenette.', 699.00, 5, '1 King Bed + 2 Single Beds', 1100, 5, 'AVAILABLE', 'CLEANED'),
('b0000000-0000-0000-0000-000000000601', 'PH1', 'PRESIDENTIAL', 'Crown Presidential Penthouse', 'The pinnacle of global luxury. Private rooftop infinity pool, personal butler, private elevator, and 360-degree ocean views.', 1499.00, 4, '2 Master King Suites', 2200, 6, 'AVAILABLE', 'CLEANED')
ON CONFLICT (room_number) DO NOTHING;

-- Insert Room Images
INSERT INTO room_images (room_id, image_url, is_primary) VALUES
('b0000000-0000-0000-0000-000000000101', 'https://images.unsplash.com/photo-1611892440504-42a792e24d32?w=800', TRUE),
('b0000000-0000-0000-0000-000000000102', 'https://images.unsplash.com/photo-1590490360182-c33d57733427?w=800', TRUE),
('b0000000-0000-0000-0000-000000000201', 'https://images.unsplash.com/photo-1582719478250-c89cae4dc85b?w=800', TRUE),
('b0000000-0000-0000-0000-000000000301', 'https://images.unsplash.com/photo-1631049307264-da0ec9d70304?w=800', TRUE),
('b0000000-0000-0000-0000-000000000401', 'https://images.unsplash.com/photo-1566665797739-1674de7a421a?w=800', TRUE),
('b0000000-0000-0000-0000-000000000501', 'https://images.unsplash.com/photo-1591088398332-8a7791972843?w=800', TRUE),
('b0000000-0000-0000-0000-000000000601', 'https://images.unsplash.com/photo-1600585154340-be6161a56a0c?w=800', TRUE);

-- Map Room Amenities
INSERT INTO room_amenities (room_id, amenity_id) VALUES
('b0000000-0000-0000-0000-000000000201', 1), ('b0000000-0000-0000-0000-000000000201', 2), ('b0000000-0000-0000-0000-000000000201', 3), ('b0000000-0000-0000-0000-000000000201', 4), ('b0000000-0000-0000-0000-000000000201', 5), ('b0000000-0000-0000-0000-000000000201', 8),
('b0000000-0000-0000-0000-000000000601', 1), ('b0000000-0000-0000-0000-000000000601', 2), ('b0000000-0000-0000-0000-000000000601', 3), ('b0000000-0000-0000-0000-000000000601', 4), ('b0000000-0000-0000-0000-000000000601', 5), ('b0000000-0000-0000-0000-000000000601', 6), ('b0000000-0000-0000-0000-000000000601', 7), ('b0000000-0000-0000-0000-000000000601', 8), ('b0000000-0000-0000-0000-000000000601', 9), ('b0000000-0000-0000-0000-000000000601', 10)
ON CONFLICT DO NOTHING;

-- Insert Coupons
INSERT INTO coupons (id, code, discount_type, discount_value, min_booking_amount, valid_from, valid_until, is_active) VALUES
(1, 'WELCOME10', 'PERCENTAGE', 10.00, 100.00, '2026-01-01 00:00:00+00', '2026-12-31 23:59:59+00', TRUE),
(2, 'LUXURY20', 'PERCENTAGE', 20.00, 300.00, '2026-01-01 00:00:00+00', '2026-12-31 23:59:59+00', TRUE),
(3, 'FLAT100', 'FIXED_AMOUNT', 100.00, 500.00, '2026-01-01 00:00:00+00', '2026-12-31 23:59:59+00', TRUE)
ON CONFLICT (code) DO NOTHING;

-- Insert FAQs
INSERT INTO faqs (id, question, answer, category) VALUES
(1, 'What are the standard check-in and check-out times?', 'Check-in begins at 3:00 PM local time, and check-out is until 11:00 AM. Early check-in and late check-out can be requested based on availability.', 'Policies'),
(2, 'Is airport transfer service available?', 'Yes! We offer 24/7 private luxury chauffeur airport transfers. You can arrange this during room booking or by contacting concierge service.', 'Services'),
(3, 'What is your cancellation policy?', 'Bookings cancelled up to 48 hours prior to arrival are eligible for a 100% full refund.', 'Bookings'),
(4, 'Do you have pet-friendly accommodations?', 'We offer select luxury suites that accommodate pets up to 25 lbs with pre-registration and a pet care deposit.', 'Policies')
ON CONFLICT (id) DO NOTHING;

alter table booking.bookings add hotel_id UUID REFERENCES hotel.hotels(id);

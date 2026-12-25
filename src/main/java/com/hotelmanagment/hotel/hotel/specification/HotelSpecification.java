package com.hotelmanagment.hotel.hotel.specification;

import com.hotelmanagment.hotel.hotel.entity.Hotels;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import org.springframework.data.jpa.domain.Specification;

public class HotelSpecification {

  public static Specification<Hotels> hasQuery(String query) {
    return (root, criteriaQuery, cb) -> {
      if (query == null || query.isBlank()) {
        return null;
      }

      String search = "%" + query.toLowerCase() + "%";

      return cb.or(
          cb.like(cb.lower(root.get("name")), search),
          cb.like(cb.lower(root.get("description")), search));
    };
  }

  public static Specification<Hotels> hasCity(String city) {
    return (root, criteriaQuery, cb) -> {
      if (city == null || city.isBlank()) {
        return null;
      }

      return cb.equal(cb.lower(root.get("city")), city.toLowerCase());
    };
  }

  public static Specification<Hotels> hasGuests(Long guests) {
    return (root, criteriaQuery, cb) -> {
      if (guests == null) {
        return null;
      }

      Join<Object, Object> roomType = root.join("roomTypes", JoinType.INNER);

      criteriaQuery.distinct(true);

      return cb.greaterThanOrEqualTo(roomType.get("capacity"), guests);
    };
  }

  public static Specification<Hotels> hasPriceRange(Double minPrice, Double maxPrice) {

    return (root, criteriaQuery, cb) -> {
      if (minPrice == null && maxPrice == null) {
        return null;
      }

      Join<Object, Object> roomType = root.join("roomTypes", JoinType.INNER);

      criteriaQuery.distinct(true);

      if (minPrice != null && maxPrice != null) {
        return cb.between(roomType.get("basePrice"), minPrice, maxPrice);
      }

      if (minPrice != null) {
        return cb.greaterThanOrEqualTo(roomType.get("basePrice"), minPrice);
      }

      return cb.lessThanOrEqualTo(roomType.get("basePrice"), maxPrice);
    };
  }
}

package com.hotelmanagment.hotel.hotel.entity;

import com.hotelmanagment.hotel.common.entity.BaseEntity;
import com.hotelmanagment.hotel.reviews.entity.Reviews;
import com.hotelmanagment.hotel.rooms.entity.RoomType;
import com.hotelmanagment.hotel.user.entity.Users;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "hotels", schema = "hotel")
public class Hotels extends BaseEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @Column(name = "name")
  private String name;

  @Column(name = "description")
  private String description;

  @Column(name = "address")
  private String address;

  @Column(name = "city")
  private String city;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "owner_id")
  private Users user;

  @OneToMany(mappedBy = "hotel", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<RoomType> roomTypes = new ArrayList<>();

  @OneToMany(mappedBy = "hotels", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<Reviews> reviews = new ArrayList<>();
}

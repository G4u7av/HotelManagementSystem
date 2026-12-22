package com.hotelmanagment.hotel.user.entity;

import com.hotelmanagment.hotel.common.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.Instant;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "userOtps", schema = "auth")
public class UserOtps extends BaseEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "user_id")
  private Users users;

  private String otp;

  @Enumerated(EnumType.STRING)
  @Column(name = "otp_purpose")
  private otp_purpose otpPurpose;

  @Column(name = "consumed_at")
  private Instant consumedAt;

  @Column(name = "expires_at")
  private Instant expiresAt;
}

enum otp_purpose {
  signup,
  reset_password,
  login,
  verify_email
}

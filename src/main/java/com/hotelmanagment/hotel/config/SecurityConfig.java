package com.hotelmanagment.hotel.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

  // @Bean
  // SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) {
  //   httpSecurity
  //       .csrf(csrf -> csrf.disable())
  //       .authorizeHttpRequests(auth ->
  //           auth.requestMatchers(HttpMethod.POST, "/api/v1/**")
  //               .permitAll()
  //               .anyRequest()
  //               .authenticated())
  //       .httpBasic(Customizer.withDefaults());
  //
  //   return httpSecurity.build();
  // }
  //

  @Bean
  SecurityFilterChain openChain(HttpSecurity http) throws Exception {
    return http.csrf(csrf -> csrf.disable())
        .authorizeHttpRequests(req -> req.anyRequest().permitAll())
        .build();
  }
}

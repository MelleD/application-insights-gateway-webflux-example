package com.application.insight.example.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;

import com.application.insight.example.filter.TokenExchangeGatewayFilterFactory;

@Configuration
@EnableWebFluxSecurity
public class TestSecurityConfig {

   @Bean
   public SecurityWebFilterChain springSecurityFilterChain( ServerHttpSecurity http) {
      return http.authorizeExchange(auth -> auth.anyExchange().permitAll()).build();
   }

   @Bean
   TokenExchangeGatewayFilterFactory tokenExchangeGatewayFilterFactory(  ) {
      return new TokenExchangeGatewayFilterFactory( );
   }


}

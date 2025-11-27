/*
 * Copyright Robert Bosch Manufacturing Solutions GmbH, Germany. All rights reserved.
 */

package com.application.insight.example.filter;

import java.util.Collections;
import java.util.List;

import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.server.ServerWebExchange;

import reactor.core.publisher.Mono;

public class TokenExchangeGatewayFilterFactory
      extends AbstractGatewayFilterFactory<AbstractGatewayFilterFactory.NameConfig> {


   public TokenExchangeGatewayFilterFactory() {
      super( NameConfig.class );
   }
   

   @Override
   public List<String> shortcutFieldOrder() {
      return Collections.singletonList( NAME_KEY );
   }

   public GatewayFilter apply() {
      return apply( (NameConfig) null );
   }

   @Override
   public GatewayFilter apply( final NameConfig config ) {
      return ( exchange, chain ) -> exchange.getPrincipal()
            .log( "token-exchange-filter" )
            .filter( AnonymousAuthenticationToken.class::isInstance )
            .cast( AnonymousAuthenticationToken.class )
            .map( principal -> withNoAuth( exchange ) )
            .switchIfEmpty( withNoAuthMono( exchange ) )
            .defaultIfEmpty( exchange )
            .flatMap( chain::filter );
   }

   ServerWebExchange withNoAuth( final ServerWebExchange exchange ) {
      throw  new ResponseStatusException( HttpStatus.UNAUTHORIZED, "No Authorization" );
   }

   Mono<ServerWebExchange> withNoAuthMono( final ServerWebExchange exchange ) {
      return Mono.error( new ResponseStatusException( HttpStatus.UNAUTHORIZED, "No Authorization" ) );
   }

}

package com.application.insight.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Import;

import com.application.insight.example.config.TestSecurityConfig;
import com.microsoft.applicationinsights.attach.ApplicationInsights;

@SpringBootApplication
@Import( TestSecurityConfig.class )
public class ApplicationInsightGatewayWebfluxApplication {

   public static void main( final String[] args ) {
      ApplicationInsights.attach();
      SpringApplication.run( ApplicationInsightGatewayWebfluxApplication.class, args );
   }

}

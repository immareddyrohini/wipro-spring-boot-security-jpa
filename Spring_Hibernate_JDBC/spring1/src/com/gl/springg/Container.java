package com.gl.springg;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Configuration
@Component("com.gl.springg")
public class Container {
   @Bean
   @Scope(value="singleton")
   public Counter getCounter() {
	   return new Counter();
   }
}

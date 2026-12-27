package com.alpha.employee_service.config;


import java.time.Duration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.alpha.employee_service.entity.Employee;

import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.serializer.JacksonJsonRedisSerializer;
import org.springframework.data.redis.serializer.RedisSerializationContext;

@Configuration
public class RedisConfig {
	
	 @Bean
	    public RedisCacheConfiguration cacheConfiguration() {

	        return RedisCacheConfiguration.defaultCacheConfig()
	                .entryTtl(Duration.ofMinutes(10))
	                .serializeValuesWith(
	                    RedisSerializationContext.SerializationPair
	                        .fromSerializer(
	                            new JacksonJsonRedisSerializer<>(Employee.class)
	                        )
	                );
	    }

}

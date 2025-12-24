package com.user.kafkauser;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@SpringBootApplication
@EnableKafka
public class KafkauserApplication {

	public static void main(String[] args) {
		SpringApplication.run(KafkauserApplication.class, args);
	}

}

package com.mail.kafkamail;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@SpringBootApplication
@EnableKafka
public class KafkamailApplication {

	public static void main(String[] args) {
		SpringApplication.run(KafkamailApplication.class, args);
	}

}

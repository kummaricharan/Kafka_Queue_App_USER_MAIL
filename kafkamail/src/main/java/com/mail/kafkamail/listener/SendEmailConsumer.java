package com.mail.kafkamail.listener;

import com.mail.kafkamail.dto.UserResponseDto;
import com.mail.kafkamail.util.EmailUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import javax.mail.Authenticator;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import tools.jackson.databind.ObjectMapper;

import java.util.Properties;

@Service
public class SendEmailConsumer {

    @Autowired
    private ObjectMapper objectMapper;

    @KafkaListener(
        id = "emailServiceConsumerGroup",
        topics = {"sendMail"}
    )
    public void handleSendMail(String message){
        System.out.println("receiving message "+message);
        System.out.println("TLSEmail Start");
        Properties props = new Properties();
        props.put("mail.smtp.host", "smtp.gmail.com"); //SMTP Host
        props.put("mail.smtp.port", "587"); //TLS Port
        props.put("mail.smtp.auth", "true"); //enable authentication
        props.put("mail.smtp.starttls.enable", "true"); //enable STARTTLS

        //create Authenticator object to pass in Session.getInstance argument
        UserResponseDto userResponseDto = objectMapper.readValue(message,UserResponseDto.class);
        Authenticator auth = new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication("abc@gmail.com", "okmfkelhoahhlmns");
            }
        };
        Session session = Session.getInstance(props, auth);

        EmailUtil.sendEmail(session, userResponseDto.getTo(),userResponseDto.getSubject(), userResponseDto.getBody());

    }
}

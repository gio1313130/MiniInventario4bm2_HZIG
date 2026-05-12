package com.example.demo.features.mail.service.impl;

import com.example.demo.features.mail.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.mail.javamail.JavaMailSender;
import jakarta.mail.internet.MimeMessage;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.io.File;

@Service
public class EmailServiceImpl implements EmailService {
    @Autowired
    private JavaMailSender mailSender;

    @Value("classpath:static/img/imagenEscom.png")
    Resource resourceFile;

    @Override
    public void enviarCorreoElectronico(String to,String subject,String text){
        MimeMessage mensaje = mailSender.createMimeMessage();
        MimeMessageHelper helper;
        try {
            helper = new MimeMessageHelper(mensaje,
                    true,
                    "UTF-8");
            helper.addAttachment("imagenEscom.png", resourceFile);
            helper.setFrom("noreply.gmail.com","Envio de correos via Spring");
            helper.setSubject(subject);
            helper.setText(text,true);
            helper.setTo(to);
            helper.setCc("gio13.hedz@gmail.com");
            helper.setBcc("asuncionez@gmail.com");
            mailSender.send(mensaje);
        }catch (Exception ex){
            ex.printStackTrace();
        }

    }

}

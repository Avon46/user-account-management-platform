package com.ahuan.memberapi.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class MailService {

    private static final Logger log = LoggerFactory.getLogger(MailService.class);

    private final JavaMailSender mailSender;

    public MailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendPasswordResetMail(String to, String resetUrl) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject("會員系統｜重設密碼通知");
        message.setText(
                "您好：\n\n" +
                "請點擊以下連結重設密碼：\n" +
                resetUrl + "\n\n" +
                "此連結僅限使用一次，並將於 15 分鐘後失效。"
        );

        mailSender.send(message);
        log.info("重設密碼信件寄送成功，to={}", to);
    }
}
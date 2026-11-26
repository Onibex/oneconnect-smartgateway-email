/*
 * SPDX-License-Identifier: LicenseRef-PolyForm-Strict-1.0.0 OR LicenseRef-PolyForm-Free-Trial-1.0.0
 * Copyright (c) 2026 Onibex, LLC. All rights reserved.
 *
 * Part of Onibex OneConnect - Email.
 * Source-available under PolyForm Strict 1.0.0 / PolyForm Free Trial 1.0.0.
 * Commercial licenses: contact@onibex.com - see LICENSE.md.
 */

package com.onibex.email.notificator.domain.email.provider;

import com.onibex.email.notificator.domain.email.config.EmailPropertiesConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Properties;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.AddressException;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

@Service
public class EmailProvider {

    private EmailPropertiesConfig emailPropertiesConfig;
    Logger log = LoggerFactory.getLogger(EmailProvider.class);

    @Autowired
    EmailProvider(EmailPropertiesConfig emailPropertiesConfig){
        this.emailPropertiesConfig=emailPropertiesConfig;
    }

    public Boolean sendEmail(String toAddres, String subject, String htmlbody, String name) {
        Session session = setUpSessionProperties();
        try {
            MimeMessage message = createMimeMessage(toAddres, subject, htmlbody,name , session);
            Transport transport = session.getTransport("smtp");
            transport.connect(
                    emailPropertiesConfig.getSmtphost(),
                    emailPropertiesConfig.getSmtpport(),
                    emailPropertiesConfig.getUser(),
                    emailPropertiesConfig.getPassword()
            );
            transport.sendMessage(message, message.getAllRecipients());
            transport.close();
            return true;
        } catch (Exception ex) {
            log.info(ex.getMessage());
            return false;
        }
    }

    private MimeMessage createMimeMessage(String toAddres, String subject, String htmlbody,String name, Session session) throws MessagingException {
        MimeMessage message = new MimeMessage(session);
        message.setFrom(new InternetAddress(emailPropertiesConfig.getSourceaddress()));
        message.addRecipient(Message.RecipientType.TO, new InternetAddress(name+"<"+toAddres+">"));
        message.setSubject(subject);
        message.setContent(htmlbody, "text/html; charset=utf-8");
        return message;
    }

    private Session setUpSessionProperties(){
        Properties properties = System.getProperties();
        properties.setProperty("mail.smtp.host", emailPropertiesConfig.getSmtphost());
        properties.put("mail.smtp.port", emailPropertiesConfig.getSmtpport().toString());
        properties.put("mail.smtp.auth", emailPropertiesConfig.getSmtpauth());
        properties.put("mail.smtp.starttls.enable", emailPropertiesConfig.getSmtpstarttlsenable());
        properties.put("mail.smtp.from", emailPropertiesConfig.getSmtpfrom());
        properties.put("mail.smtp.ssl.protocols", emailPropertiesConfig.getSmtpsslprotocols());
        return Session.getDefaultInstance(properties);
    }
}

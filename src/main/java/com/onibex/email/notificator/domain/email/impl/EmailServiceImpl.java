/*
 * SPDX-License-Identifier: LicenseRef-PolyForm-Strict-1.0.0 OR LicenseRef-PolyForm-Free-Trial-1.0.0
 * Copyright (c) 2026 Onibex, LLC. All rights reserved.
 *
 * Part of Onibex OneConnect - Email.
 * Source-available under PolyForm Strict 1.0.0 / PolyForm Free Trial 1.0.0.
 * Commercial licenses: contact@onibex.com - see LICENSE.md.
 */

package com.onibex.email.notificator.domain.email.impl;

import com.onibex.email.notificator.app.rest.request.EmailRequest;
import com.onibex.email.notificator.domain.email.IEmailSerivce;
import com.onibex.email.notificator.domain.email.config.EmailPropertiesConfig;
import com.onibex.email.notificator.domain.email.provider.EmailProvider;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmailServiceImpl implements IEmailSerivce {

    Logger log = LoggerFactory.getLogger(EmailServiceImpl.class);

    private EmailPropertiesConfig emailPropertiesConfig;
    private EmailProvider mailSender;

    @Autowired
    EmailServiceImpl(EmailPropertiesConfig emailPropertiesConfig, EmailProvider mailSender){
        this.emailPropertiesConfig=emailPropertiesConfig;
        this.mailSender=mailSender;
    }

    public Boolean proccessEmail(EmailRequest emailRequest) {
        return mailSender.sendEmail(emailRequest.getEmail(),emailRequest.getSubject(),emailRequest.getHtmlbody(), emailRequest.getName());
    }

}

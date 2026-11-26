/*
 * SPDX-License-Identifier: LicenseRef-PolyForm-Strict-1.0.0 OR LicenseRef-PolyForm-Free-Trial-1.0.0
 * Copyright (c) 2026 Onibex, LLC. All rights reserved.
 *
 * Part of Onibex OneConnect - Email.
 * Source-available under PolyForm Strict 1.0.0 / PolyForm Free Trial 1.0.0.
 * Commercial licenses: contact@onibex.com - see LICENSE.md.
 */

package com.onibex.email.notificator.app.rest.controller;

import com.onibex.email.notificator.app.rest.request.EmailRequest;
import com.onibex.email.notificator.domain.email.IEmailSerivce;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = {"/api/v1/email"})
public class EmailController {

    private final IEmailSerivce emailService;

    @Autowired
    public EmailController(IEmailSerivce emailService) {
        this.emailService = emailService;
    }

    @RequestMapping(method = {RequestMethod.POST},value = {"/emailrequest"},produces = {"application/json"})
    public ResponseEntity emailRequest(@RequestBody EmailRequest emailRequest){
        Boolean request = emailService.proccessEmail(emailRequest);
        if(request){
            return new ResponseEntity<>(true,HttpStatus.OK);
        }else {
            return new ResponseEntity<>(false, HttpStatus.BAD_REQUEST);
        }
    }

}

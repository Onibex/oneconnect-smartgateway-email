/*
 * SPDX-License-Identifier: LicenseRef-PolyForm-Strict-1.0.0 OR LicenseRef-PolyForm-Free-Trial-1.0.0
 * Copyright (c) 2026 Onibex, LLC. All rights reserved.
 *
 * Part of Onibex OneConnect - Email.
 * Source-available under PolyForm Strict 1.0.0 / PolyForm Free Trial 1.0.0.
 * Commercial licenses: contact@onibex.com - see LICENSE.md.
 */

package com.onibex.email.notificator.domain.email.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@ConfigurationProperties(prefix = "email")
@Configuration("email-conf")
public class EmailPropertiesConfig {

    private String sourceaddress;
    private String smtphost;
    private Integer smtpport;
    private String smtpauth;
    private String smtpstarttlsenable;
    private String smtpfrom;
    private String smtpsslprotocols;
    private String user;
    private String password;

    public String getSourceaddress() {
        return sourceaddress;
    }

    public void setSourceaddress(String sourceaddress) {
        this.sourceaddress = sourceaddress;
    }

    public String getSmtphost() {
        return smtphost;
    }

    public void setSmtphost(String smtphost) {
        this.smtphost = smtphost;
    }

    public Integer getSmtpport() {
        return smtpport;
    }

    public void setSmtpport(Integer smtpport) {
        this.smtpport = smtpport;
    }

    public String getSmtpauth() {
        return smtpauth;
    }

    public void setSmtpauth(String smtpauth) {
        this.smtpauth = smtpauth;
    }

    public String getSmtpstarttlsenable() {
        return smtpstarttlsenable;
    }

    public void setSmtpstarttlsenable(String smtpstarttlsenable) {
        this.smtpstarttlsenable = smtpstarttlsenable;
    }

    public String getSmtpfrom() {
        return smtpfrom;
    }

    public void setSmtpfrom(String smtpfrom) {
        this.smtpfrom = smtpfrom;
    }

    public String getSmtpsslprotocols() {
        return smtpsslprotocols;
    }

    public void setSmtpsslprotocols(String smtpsslprotocols) {
        this.smtpsslprotocols = smtpsslprotocols;
    }

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

}

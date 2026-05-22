package com.sslmonitor.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CertificateInfo {
    private String domain;
    private String subject;
    private String issuer;
    private Date validFrom;
    private Date validTo;
    private long daysUntilExpiry;
    private String signatureAlgorithm;
    private String publicKeyAlgorithm;
    private int publicKeySize;
    private List<String> sanList;
    private String serialNumber;
    private String version;
    private boolean chainValid;
    private List<ChainCertificate> chain;
    private String error;
    private boolean success;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ChainCertificate {
        private String subject;
        private String issuer;
        private Date validFrom;
        private Date validTo;
        private String signatureAlgorithm;
        private boolean isRoot;
    }
}

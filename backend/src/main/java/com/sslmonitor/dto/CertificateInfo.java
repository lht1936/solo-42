package com.sslmonitor.dto;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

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

    public CertificateInfo() {
    }

    public CertificateInfo(String domain, String subject, String issuer, Date validFrom, Date validTo,
                           long daysUntilExpiry, String signatureAlgorithm, String publicKeyAlgorithm,
                           int publicKeySize, List<String> sanList, String serialNumber, String version,
                           boolean chainValid, List<ChainCertificate> chain, String error, boolean success) {
        this.domain = domain;
        this.subject = subject;
        this.issuer = issuer;
        this.validFrom = validFrom;
        this.validTo = validTo;
        this.daysUntilExpiry = daysUntilExpiry;
        this.signatureAlgorithm = signatureAlgorithm;
        this.publicKeyAlgorithm = publicKeyAlgorithm;
        this.publicKeySize = publicKeySize;
        this.sanList = sanList;
        this.serialNumber = serialNumber;
        this.version = version;
        this.chainValid = chainValid;
        this.chain = chain;
        this.error = error;
        this.success = success;
    }

    public static CertificateInfoBuilder builder() {
        return new CertificateInfoBuilder();
    }

    public static class CertificateInfoBuilder {
        private String domain;
        private String subject;
        private String issuer;
        private Date validFrom;
        private Date validTo;
        private long daysUntilExpiry;
        private String signatureAlgorithm;
        private String publicKeyAlgorithm;
        private int publicKeySize;
        private List<String> sanList = new ArrayList<>();
        private String serialNumber;
        private String version;
        private boolean chainValid;
        private List<ChainCertificate> chain = new ArrayList<>();
        private String error;
        private boolean success;

        public CertificateInfoBuilder domain(String domain) {
            this.domain = domain;
            return this;
        }

        public CertificateInfoBuilder subject(String subject) {
            this.subject = subject;
            return this;
        }

        public CertificateInfoBuilder issuer(String issuer) {
            this.issuer = issuer;
            return this;
        }

        public CertificateInfoBuilder validFrom(Date validFrom) {
            this.validFrom = validFrom;
            return this;
        }

        public CertificateInfoBuilder validTo(Date validTo) {
            this.validTo = validTo;
            return this;
        }

        public CertificateInfoBuilder daysUntilExpiry(long daysUntilExpiry) {
            this.daysUntilExpiry = daysUntilExpiry;
            return this;
        }

        public CertificateInfoBuilder signatureAlgorithm(String signatureAlgorithm) {
            this.signatureAlgorithm = signatureAlgorithm;
            return this;
        }

        public CertificateInfoBuilder publicKeyAlgorithm(String publicKeyAlgorithm) {
            this.publicKeyAlgorithm = publicKeyAlgorithm;
            return this;
        }

        public CertificateInfoBuilder publicKeySize(int publicKeySize) {
            this.publicKeySize = publicKeySize;
            return this;
        }

        public CertificateInfoBuilder sanList(List<String> sanList) {
            this.sanList = sanList;
            return this;
        }

        public CertificateInfoBuilder serialNumber(String serialNumber) {
            this.serialNumber = serialNumber;
            return this;
        }

        public CertificateInfoBuilder version(String version) {
            this.version = version;
            return this;
        }

        public CertificateInfoBuilder chainValid(boolean chainValid) {
            this.chainValid = chainValid;
            return this;
        }

        public CertificateInfoBuilder chain(List<ChainCertificate> chain) {
            this.chain = chain;
            return this;
        }

        public CertificateInfoBuilder error(String error) {
            this.error = error;
            return this;
        }

        public CertificateInfoBuilder success(boolean success) {
            this.success = success;
            return this;
        }

        public CertificateInfo build() {
            return new CertificateInfo(domain, subject, issuer, validFrom, validTo, daysUntilExpiry,
                    signatureAlgorithm, publicKeyAlgorithm, publicKeySize, sanList, serialNumber,
                    version, chainValid, chain, error, success);
        }
    }

    public static class ChainCertificate {
        private String subject;
        private String issuer;
        private Date validFrom;
        private Date validTo;
        private String signatureAlgorithm;
        private boolean isRoot;

        public ChainCertificate() {
        }

        public ChainCertificate(String subject, String issuer, Date validFrom, Date validTo,
                                String signatureAlgorithm, boolean isRoot) {
            this.subject = subject;
            this.issuer = issuer;
            this.validFrom = validFrom;
            this.validTo = validTo;
            this.signatureAlgorithm = signatureAlgorithm;
            this.isRoot = isRoot;
        }

        public static ChainCertificateBuilder builder() {
            return new ChainCertificateBuilder();
        }

        public static class ChainCertificateBuilder {
            private String subject;
            private String issuer;
            private Date validFrom;
            private Date validTo;
            private String signatureAlgorithm;
            private boolean isRoot;

            public ChainCertificateBuilder subject(String subject) {
                this.subject = subject;
                return this;
            }

            public ChainCertificateBuilder issuer(String issuer) {
                this.issuer = issuer;
                return this;
            }

            public ChainCertificateBuilder validFrom(Date validFrom) {
                this.validFrom = validFrom;
                return this;
            }

            public ChainCertificateBuilder validTo(Date validTo) {
                this.validTo = validTo;
                return this;
            }

            public ChainCertificateBuilder signatureAlgorithm(String signatureAlgorithm) {
                this.signatureAlgorithm = signatureAlgorithm;
                return this;
            }

            public ChainCertificateBuilder isRoot(boolean isRoot) {
                this.isRoot = isRoot;
                return this;
            }

            public ChainCertificate build() {
                return new ChainCertificate(subject, issuer, validFrom, validTo, signatureAlgorithm, isRoot);
            }
        }

        public String getSubject() { return subject; }
        public void setSubject(String subject) { this.subject = subject; }
        public String getIssuer() { return issuer; }
        public void setIssuer(String issuer) { this.issuer = issuer; }
        public Date getValidFrom() { return validFrom; }
        public void setValidFrom(Date validFrom) { this.validFrom = validFrom; }
        public Date getValidTo() { return validTo; }
        public void setValidTo(Date validTo) { this.validTo = validTo; }
        public String getSignatureAlgorithm() { return signatureAlgorithm; }
        public void setSignatureAlgorithm(String signatureAlgorithm) { this.signatureAlgorithm = signatureAlgorithm; }
        public boolean isRoot() { return isRoot; }
        public void setRoot(boolean root) { isRoot = root; }
    }

    public String getDomain() { return domain; }
    public void setDomain(String domain) { this.domain = domain; }
    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }
    public String getIssuer() { return issuer; }
    public void setIssuer(String issuer) { this.issuer = issuer; }
    public Date getValidFrom() { return validFrom; }
    public void setValidFrom(Date validFrom) { this.validFrom = validFrom; }
    public Date getValidTo() { return validTo; }
    public void setValidTo(Date validTo) { this.validTo = validTo; }
    public long getDaysUntilExpiry() { return daysUntilExpiry; }
    public void setDaysUntilExpiry(long daysUntilExpiry) { this.daysUntilExpiry = daysUntilExpiry; }
    public String getSignatureAlgorithm() { return signatureAlgorithm; }
    public void setSignatureAlgorithm(String signatureAlgorithm) { this.signatureAlgorithm = signatureAlgorithm; }
    public String getPublicKeyAlgorithm() { return publicKeyAlgorithm; }
    public void setPublicKeyAlgorithm(String publicKeyAlgorithm) { this.publicKeyAlgorithm = publicKeyAlgorithm; }
    public int getPublicKeySize() { return publicKeySize; }
    public void setPublicKeySize(int publicKeySize) { this.publicKeySize = publicKeySize; }
    public List<String> getSanList() { return sanList; }
    public void setSanList(List<String> sanList) { this.sanList = sanList; }
    public String getSerialNumber() { return serialNumber; }
    public void setSerialNumber(String serialNumber) { this.serialNumber = serialNumber; }
    public String getVersion() { return version; }
    public void setVersion(String version) { this.version = version; }
    public boolean isChainValid() { return chainValid; }
    public void setChainValid(boolean chainValid) { this.chainValid = chainValid; }
    public List<ChainCertificate> getChain() { return chain; }
    public void setChain(List<ChainCertificate> chain) { this.chain = chain; }
    public String getError() { return error; }
    public void setError(String error) { this.error = error; }
    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }
}

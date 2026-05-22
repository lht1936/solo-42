package com.sslmonitor.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "monitored_domains")
public class MonitoredDomain {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String domain;

    private String email;

    private boolean alertEnabled;

    private Integer daysBeforeAlert;

    private LocalDateTime lastChecked;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    public MonitoredDomain() {
    }

    public MonitoredDomain(Long id, String domain, String email, boolean alertEnabled,
                           Integer daysBeforeAlert, LocalDateTime lastChecked,
                           LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.domain = domain;
        this.email = email;
        this.alertEnabled = alertEnabled;
        this.daysBeforeAlert = daysBeforeAlert;
        this.lastChecked = lastChecked;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public static MonitoredDomainBuilder builder() {
        return new MonitoredDomainBuilder();
    }

    public static class MonitoredDomainBuilder {
        private Long id;
        private String domain;
        private String email;
        private boolean alertEnabled;
        private Integer daysBeforeAlert;
        private LocalDateTime lastChecked;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;

        public MonitoredDomainBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public MonitoredDomainBuilder domain(String domain) {
            this.domain = domain;
            return this;
        }

        public MonitoredDomainBuilder email(String email) {
            this.email = email;
            return this;
        }

        public MonitoredDomainBuilder alertEnabled(boolean alertEnabled) {
            this.alertEnabled = alertEnabled;
            return this;
        }

        public MonitoredDomainBuilder daysBeforeAlert(Integer daysBeforeAlert) {
            this.daysBeforeAlert = daysBeforeAlert;
            return this;
        }

        public MonitoredDomainBuilder lastChecked(LocalDateTime lastChecked) {
            this.lastChecked = lastChecked;
            return this;
        }

        public MonitoredDomainBuilder createdAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        public MonitoredDomainBuilder updatedAt(LocalDateTime updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        public MonitoredDomain build() {
            return new MonitoredDomain(id, domain, email, alertEnabled, daysBeforeAlert,
                    lastChecked, createdAt, updatedAt);
        }
    }

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getDomain() { return domain; }
    public void setDomain(String domain) { this.domain = domain; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public boolean isAlertEnabled() { return alertEnabled; }
    public void setAlertEnabled(boolean alertEnabled) { this.alertEnabled = alertEnabled; }
    public Integer getDaysBeforeAlert() { return daysBeforeAlert; }
    public void setDaysBeforeAlert(Integer daysBeforeAlert) { this.daysBeforeAlert = daysBeforeAlert; }
    public LocalDateTime getLastChecked() { return lastChecked; }
    public void setLastChecked(LocalDateTime lastChecked) { this.lastChecked = lastChecked; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}

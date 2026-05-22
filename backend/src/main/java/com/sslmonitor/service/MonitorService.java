package com.sslmonitor.service;

import com.sslmonitor.dto.CertificateInfo;
import com.sslmonitor.entity.MonitoredDomain;
import com.sslmonitor.repository.MonitoredDomainRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class MonitorService {

    private final MonitoredDomainRepository monitoredDomainRepository;
    private final SslCertificateService sslCertificateService;
    private final EmailService emailService;

    @Value("${monitor.days.before.expiry:30}")
    private int defaultDaysBeforeAlert;

    public MonitorService(MonitoredDomainRepository monitoredDomainRepository,
                          SslCertificateService sslCertificateService,
                          EmailService emailService) {
        this.monitoredDomainRepository = monitoredDomainRepository;
        this.sslCertificateService = sslCertificateService;
        this.emailService = emailService;
    }

    public List<MonitoredDomain> getAllMonitoredDomains() {
        return monitoredDomainRepository.findAll();
    }

    public Optional<MonitoredDomain> getMonitoredDomainById(Long id) {
        return monitoredDomainRepository.findById(id);
    }

    public MonitoredDomain addMonitoredDomain(String domain, String email, boolean alertEnabled, Integer daysBeforeAlert) {
        if (monitoredDomainRepository.existsByDomain(domain)) {
            return monitoredDomainRepository.findByDomain(domain).orElse(null);
        }

        MonitoredDomain monitoredDomain = MonitoredDomain.builder()
                .domain(domain)
                .email(email)
                .alertEnabled(alertEnabled)
                .daysBeforeAlert(daysBeforeAlert != null ? daysBeforeAlert : defaultDaysBeforeAlert)
                .build();

        return monitoredDomainRepository.save(monitoredDomain);
    }

    public void deleteMonitoredDomain(Long id) {
        monitoredDomainRepository.deleteById(id);
    }

    public CertificateInfo checkDomainCertificate(Long id) {
        return monitoredDomainRepository.findById(id)
                .map(domain -> {
                    CertificateInfo certInfo = sslCertificateService.getCertificateInfo(domain.getDomain());
                    domain.setLastChecked(LocalDateTime.now());
                    monitoredDomainRepository.save(domain);
                    return certInfo;
                })
                .orElse(null);
    }

    @Scheduled(cron = "0 0 8 * * ?")
    public void checkAllMonitoredDomains() {
        List<MonitoredDomain> domains = monitoredDomainRepository.findByAlertEnabledTrue();

        for (MonitoredDomain domain : domains) {
            CertificateInfo certInfo = sslCertificateService.getCertificateInfo(domain.getDomain());
            domain.setLastChecked(LocalDateTime.now());
            monitoredDomainRepository.save(domain);

            if (certInfo.isSuccess() && certInfo.getDaysUntilExpiry() <= domain.getDaysBeforeAlert()) {
                if (domain.getEmail() != null && !domain.getEmail().isEmpty()) {
                    emailService.sendExpiryAlert(domain.getEmail(), domain.getDomain(), certInfo.getDaysUntilExpiry());
                }
            }
        }
    }

    public CertificateInfo checkDomainAndUpdate(Long id) {
        return checkDomainCertificate(id);
    }
}

package com.sslmonitor.controller;

import com.sslmonitor.dto.CertificateInfo;
import com.sslmonitor.entity.MonitoredDomain;
import com.sslmonitor.service.MonitorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/monitor")
@CrossOrigin(origins = "http://localhost:5173")
public class MonitorController {

    private final MonitorService monitorService;

    public MonitorController(MonitorService monitorService) {
        this.monitorService = monitorService;
    }

    @GetMapping
    public ResponseEntity<List<MonitoredDomain>> getAllMonitoredDomains() {
        return ResponseEntity.ok(monitorService.getAllMonitoredDomains());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MonitoredDomain> getMonitoredDomainById(@PathVariable Long id) {
        return monitorService.getMonitoredDomainById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<MonitoredDomain> addMonitoredDomain(@RequestBody Map<String, Object> request) {
        String domain = (String) request.get("domain");
        String email = (String) request.get("email");
        boolean alertEnabled = request.containsKey("alertEnabled") ? (Boolean) request.get("alertEnabled") : true;
        Integer daysBeforeAlert = request.containsKey("daysBeforeAlert") ? (Integer) request.get("daysBeforeAlert") : null;

        MonitoredDomain result = monitorService.addMonitoredDomain(domain, email, alertEnabled, daysBeforeAlert);
        return ResponseEntity.ok(result);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMonitoredDomain(@PathVariable Long id) {
        monitorService.deleteMonitoredDomain(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/check")
    public ResponseEntity<CertificateInfo> checkDomainCertificate(@PathVariable Long id) {
        CertificateInfo certInfo = monitorService.checkDomainCertificate(id);
        if (certInfo != null) {
            return ResponseEntity.ok(certInfo);
        }
        return ResponseEntity.notFound().build();
    }
}

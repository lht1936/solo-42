package com.sslmonitor.controller;

import com.sslmonitor.dto.CertificateInfo;
import com.sslmonitor.service.SslCertificateService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/certificate")
@CrossOrigin(origins = "http://localhost:5173")
public class CertificateController {

    private final SslCertificateService sslCertificateService;

    public CertificateController(SslCertificateService sslCertificateService) {
        this.sslCertificateService = sslCertificateService;
    }

    @GetMapping
    public ResponseEntity<CertificateInfo> getCertificateInfo(@RequestParam String domain) {
        CertificateInfo certInfo = sslCertificateService.getCertificateInfo(domain);
        return ResponseEntity.ok(certInfo);
    }
}

package com.sslmonitor.controller;

import com.sslmonitor.dto.CertificateInfo;
import com.sslmonitor.service.SslCertificateService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/certificate")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class CertificateController {

    private final SslCertificateService sslCertificateService;

    @GetMapping
    public ResponseEntity<CertificateInfo> getCertificateInfo(@RequestParam String domain) {
        CertificateInfo certInfo = sslCertificateService.getCertificateInfo(domain);
        return ResponseEntity.ok(certInfo);
    }
}

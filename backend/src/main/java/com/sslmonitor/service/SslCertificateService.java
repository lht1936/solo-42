package com.sslmonitor.service;

import com.sslmonitor.dto.CertificateInfo;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.net.ssl.*;
import java.security.PublicKey;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.security.interfaces.RSAPublicKey;
import java.util.*;
import java.util.concurrent.TimeUnit;

@Service
public class SslCertificateService {

    @Value("${ssl.connection.timeout:5000}")
    private int connectionTimeout;

    @Value("${ssl.read.timeout:10000}")
    private int readTimeout;

    public CertificateInfo getCertificateInfo(String domain) {
        String cleanDomain = domain.replaceAll("^(https?://)?", "").replaceAll("/.*$", "").trim();

        CertificateInfo.CertificateInfoBuilder builder = CertificateInfo.builder()
                .domain(cleanDomain)
                .success(false);

        try {
            SSLContext sslContext = SSLContext.getInstance("TLS");
            sslContext.init(null, new TrustManager[]{new X509TrustManager() {
                @Override
                public void checkClientTrusted(X509Certificate[] chain, String authType) {
                }

                @Override
                public void checkServerTrusted(X509Certificate[] chain, String authType) {
                }

                @Override
                public X509Certificate[] getAcceptedIssuers() {
                    return new X509Certificate[0];
                }
            }}, new java.security.SecureRandom());

            SSLSocketFactory factory = sslContext.getSocketFactory();

            try (SSLSocket socket = (SSLSocket) factory.createSocket()) {
                socket.connect(new java.net.InetSocketAddress(cleanDomain, 443), connectionTimeout);
                socket.setSoTimeout(readTimeout);
                socket.startHandshake();

                Certificate[] certificates = socket.getSession().getPeerCertificates();

                if (certificates.length > 0 && certificates[0] instanceof X509Certificate) {
                    X509Certificate serverCert = (X509Certificate) certificates[0];

                    Date now = new Date();
                    long diff = serverCert.getNotAfter().getTime() - now.getTime();
                    long daysUntilExpiry = TimeUnit.MILLISECONDS.toDays(diff);

                    PublicKey publicKey = serverCert.getPublicKey();
                    int keySize = publicKey instanceof RSAPublicKey ?
                            ((RSAPublicKey) publicKey).getModulus().bitLength() : 0;

                    List<String> sanList = extractSANs(serverCert);
                    boolean chainValid = validateCertificateChain(certificates);
                    List<CertificateInfo.ChainCertificate> chainInfo = buildChainInfo(certificates);

                    builder
                            .subject(serverCert.getSubjectX500Principal().getName())
                            .issuer(serverCert.getIssuerX500Principal().getName())
                            .validFrom(serverCert.getNotBefore())
                            .validTo(serverCert.getNotAfter())
                            .daysUntilExpiry(daysUntilExpiry)
                            .signatureAlgorithm(serverCert.getSigAlgName())
                            .publicKeyAlgorithm(publicKey.getAlgorithm())
                            .publicKeySize(keySize)
                            .sanList(sanList)
                            .serialNumber(serverCert.getSerialNumber().toString(16).toUpperCase())
                            .version("V" + serverCert.getVersion())
                            .chainValid(chainValid)
                            .chain(chainInfo)
                            .success(true);
                }
            }
        } catch (Exception e) {
            builder.error(e.getMessage());
        }

        return builder.build();
    }

    private List<String> extractSANs(X509Certificate cert) {
        List<String> sanList = new ArrayList<>();
        try {
            Collection<List<?>> subjectAltNames = cert.getSubjectAlternativeNames();
            if (subjectAltNames != null) {
                for (List<?> san : subjectAltNames) {
                    if (san.size() >= 2) {
                        int type = (Integer) san.get(0);
                        if (type == 2) {
                            sanList.add((String) san.get(1));
                        }
                    }
                }
            }
        } catch (Exception e) {
            // ignore
        }
        return sanList;
    }

    private boolean validateCertificateChain(Certificate[] certificates) {
        if (certificates == null || certificates.length == 0) {
            return false;
        }

        try {
            for (int i = 0; i < certificates.length - 1; i++) {
                X509Certificate current = (X509Certificate) certificates[i];
                X509Certificate issuer = (X509Certificate) certificates[i + 1];

                current.verify(issuer.getPublicKey());
            }

            if (certificates.length > 0) {
                X509Certificate last = (X509Certificate) certificates[certificates.length - 1];
                if (last.getSubjectX500Principal().equals(last.getIssuerX500Principal())) {
                    last.verify(last.getPublicKey());
                }
            }

            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private List<CertificateInfo.ChainCertificate> buildChainInfo(Certificate[] certificates) {
        List<CertificateInfo.ChainCertificate> chainInfo = new ArrayList<>();

        for (int i = 0; i < certificates.length; i++) {
            X509Certificate cert = (X509Certificate) certificates[i];
            boolean isRoot = cert.getSubjectX500Principal().equals(cert.getIssuerX500Principal());

            chainInfo.add(CertificateInfo.ChainCertificate.builder()
                    .subject(cert.getSubjectX500Principal().getName())
                    .issuer(cert.getIssuerX500Principal().getName())
                    .validFrom(cert.getNotBefore())
                    .validTo(cert.getNotAfter())
                    .signatureAlgorithm(cert.getSigAlgName())
                    .isRoot(isRoot)
                    .build());
        }

        return chainInfo;
    }
}

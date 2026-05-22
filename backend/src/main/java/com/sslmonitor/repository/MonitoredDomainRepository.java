package com.sslmonitor.repository;

import com.sslmonitor.entity.MonitoredDomain;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MonitoredDomainRepository extends JpaRepository<MonitoredDomain, Long> {

    Optional<MonitoredDomain> findByDomain(String domain);

    List<MonitoredDomain> findByAlertEnabledTrue();

    boolean existsByDomain(String domain);
}

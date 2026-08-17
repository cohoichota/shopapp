package com.project.shopapp.components;

import java.net.InetAddress;

import org.springframework.boot.health.contributor.Health;
import org.springframework.boot.health.contributor.HealthIndicator;
import org.springframework.stereotype.Component;

@Component
public class CustomHealthCheck implements HealthIndicator {

  @Override
  public Health health() {
    try {
      String computerName = InetAddress.getLocalHost().getHostName();

      return Health.up()
          .withDetail("computerName", computerName)
          .build();

    } catch (Exception e) {
      return Health.down()
          .withDetail("error", e.getMessage())
          .build();
    }
  }
}
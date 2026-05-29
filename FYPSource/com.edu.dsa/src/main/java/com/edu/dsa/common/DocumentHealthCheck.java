package com.edu.dsa.common;

import com.codahale.metrics.health.HealthCheck;
import com.edu.dsa.persistant.DocumentService;

public class DocumentHealthCheck extends HealthCheck {
  private static final String HEALTHY = "The Verification Service is healthy for read and write";
  private static final String UNHEALTHY = "The Verification Service is not healthy. ";
  private static final String MESSAGE_PLACEHOLDER = "{}";

  private final DocumentService tenantService;

  public DocumentHealthCheck(DocumentService tenantService) {
    this.tenantService = tenantService;
  }

  @Override
  public Result check() throws Exception {
    String mySqlHealthStatus = tenantService.performHealthCheck();

    if (mySqlHealthStatus == null) {
      return Result.healthy(HEALTHY);
    } else {
      return Result.unhealthy(UNHEALTHY + MESSAGE_PLACEHOLDER, mySqlHealthStatus);
    }
  }
}

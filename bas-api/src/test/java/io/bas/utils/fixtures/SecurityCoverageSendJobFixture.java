package io.bas.utils.fixtures;

import io.bas.database.model.SecurityCoverageSendJob;

public class SecurityCoverageSendJobFixture {
  public static SecurityCoverageSendJob createDefaultSecurityCoverageSendJob() {
    SecurityCoverageSendJob securityCoverageSendJob = new SecurityCoverageSendJob();
    securityCoverageSendJob.setStatus("PENDING");
    return securityCoverageSendJob;
  }
}

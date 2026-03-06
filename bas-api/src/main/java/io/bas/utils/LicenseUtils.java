package io.bas.utils;

import io.bas.ee.License;
import io.bas.ee.LicenseTypeEnum;

public class LicenseUtils {

  public static String computeXtmHubContractLevel(License license) {
    if (license.isLicenseEnterprise()) {
      if (license.getType() == LicenseTypeEnum.trial) {
        return "trial";
      }
      return "EE";
    }
    return "CE";
  }
}

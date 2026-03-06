package io.bas.config;

import org.springframework.security.core.context.SecurityContextHolder;

public class SessionHelper {

  private SessionHelper() {}

  public static final String ANONYMOUS_USER = "anonymousUser";

  public static BASPrincipal currentUser() {
    if (SecurityContextHolder.getContext().getAuthentication() == null) {
      return new BASAnonymous();
    }
    Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    if (ANONYMOUS_USER.equals(principal)) {
      return new BASAnonymous();
    }
    return (BASPrincipal) principal;
  }
}

package io.bas.security.token;

import io.jsonwebtoken.JwtException;
import io.bas.opencti.errors.ConnectorError;

public interface ExtractorBase {
  String extractToken(String value) throws ConnectorError, JwtException;
}

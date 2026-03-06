package io.bas.opencti.errors;

public class ConnectorError extends Exception {
  public ConnectorError(String message) {
    super(message);
  }
}

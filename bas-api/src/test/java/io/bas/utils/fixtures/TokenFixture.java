package io.bas.utils.fixtures;

import io.bas.database.model.Token;
import java.time.Instant;

public class TokenFixture {
  public static Token getTokenWithValue(String value) {
    Token token = new Token();
    token.setValue(value);
    token.setCreated(Instant.now());
    return token;
  }
}

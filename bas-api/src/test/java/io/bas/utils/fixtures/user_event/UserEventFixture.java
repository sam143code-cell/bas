package io.bas.utils.fixtures.user_event;

import io.bas.database.model.User;
import io.bas.database.model.UserEvent;
import io.bas.database.model.UserEventType;

public class UserEventFixture {

  public static UserEvent getUserEventLogin(User user) {
    UserEvent userEvent = new UserEvent();
    userEvent.setUser(user);
    userEvent.setType(UserEventType.LOGIN_SUCCESS);
    return userEvent;
  }
}

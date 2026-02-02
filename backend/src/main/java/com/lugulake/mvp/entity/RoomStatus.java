package com.lugulake.mvp.entity;

import com.fasterxml.jackson.annotation.JsonValue;

public enum RoomStatus {
  ONLINE("online"),
  OFFLINE("offline");

  private final String value;

  RoomStatus(String value) {
    this.value = value;
  }

  @JsonValue
  public String getValue() {
    return value;
  }
}

package com.lugulake.mvp.entity;

import com.fasterxml.jackson.annotation.JsonValue;
import com.fasterxml.jackson.annotation.JsonCreator;

public enum ViewType {
  LAKE("lake"),
  MOUNTAIN("mountain");

  private final String value;

  ViewType(String value) {
    this.value = value;
  }

  @JsonValue
  public String getValue() {
    return value;
  }

  @JsonCreator
  public static ViewType fromValue(String value) {
    for (ViewType type : values()) {
      if (type.value.equalsIgnoreCase(value) || type.name().equalsIgnoreCase(value)) {
        return type;
      }
    }
    throw new IllegalArgumentException("Unknown view type: " + value);
  }
}

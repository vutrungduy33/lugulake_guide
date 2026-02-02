package com.lugulake.mvp.entity;

import com.fasterxml.jackson.annotation.JsonValue;

public enum OrderStatus {
  PENDING_PAYMENT("pending_payment"),
  PAID("paid"),
  CHECKED_IN("checked_in"),
  COMPLETED("completed"),
  REFUND_PENDING("refund_pending"),
  REFUNDED("refunded"),
  CANCELLED("cancelled");

  private final String value;

  OrderStatus(String value) {
    this.value = value;
  }

  @JsonValue
  public String getValue() {
    return value;
  }
}

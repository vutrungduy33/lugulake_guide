package com.lugulake.mvp.dto;

public class PayResponse {
  private Long orderId;
  private String status;
  private Integer amount;

  public PayResponse(Long orderId, String status, Integer amount) {
    this.orderId = orderId;
    this.status = status;
    this.amount = amount;
  }

  public Long getOrderId() {
    return orderId;
  }

  public String getStatus() {
    return status;
  }

  public Integer getAmount() {
    return amount;
  }
}

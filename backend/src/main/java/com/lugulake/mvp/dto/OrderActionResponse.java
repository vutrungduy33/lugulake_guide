package com.lugulake.mvp.dto;

public class OrderActionResponse {
  private String status;

  public OrderActionResponse(String status) {
    this.status = status;
  }

  public String getStatus() {
    return status;
  }
}

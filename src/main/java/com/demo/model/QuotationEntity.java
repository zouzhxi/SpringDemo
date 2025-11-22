package com.demo.model;

import java.util.Date;
import java.util.List;

public class QuotationEntity {
    private String quotationNo;         // 报价单号
    private Date createTime;            // 创建时间
    private String customerName;        // 客户名称
    private List<FreightResultEntity> items;  // 报价项目
    private double totalAmount;         // 总金额
    private String remark;              // 备注

    // Getter and Setter methods
    public String getQuotationNo() {
        return quotationNo;
    }

    public void setQuotationNo(String quotationNo) {
        this.quotationNo = quotationNo;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public List<FreightResultEntity> getItems() {
        return items;
    }

    public void setItems(List<FreightResultEntity> items) {
        this.items = items;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }
}
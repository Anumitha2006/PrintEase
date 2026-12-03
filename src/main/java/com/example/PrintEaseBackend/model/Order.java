
package com.example.PrintEaseBackend.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "orders")
public class Order {

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public String getRollNo() {
        return rollNo;
    }

    public void setRollNo(String rollNo) {
        this.rollNo = rollNo;
    }

    public String getDocumentName() {
        return documentName;
    }

    public void setDocumentName(String documentName) {
        this.documentName = documentName;
    }

    public String getPrintSize() {
        return printSize;
    }

    public void setPrintSize(String printSize) {
        this.printSize = printSize;
    }

    public String getPrintColour() {
        return printColour;
    }

    public void setPrintColour(String printColour) {
        this.printColour = printColour;
    }

    public String getPrintSide() {
        return printSide;
    }

    public void setPrintSide(String printSide) {
        this.printSide = printSide;
    }

    public String getBinding() {
        return binding;
    }

    public void setBinding(String binding) {
        this.binding = binding;
    }

    public String getBindingColour() {
        return bindingColour;
    }

    public void setBindingColour(String bindingColour) {
        this.bindingColour = bindingColour;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public String getPrintingStatus() {
        return printingStatus;
    }

    public void setPrintingStatus(String printingStatus) {
        this.printingStatus = printingStatus;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "order_id")
    private Long orderId;

    @Column(name = "roll_no", nullable = false)
    private String rollNo;

    @Column(name = "document_name", nullable = false)
    private String documentName;

    @Column(name = "print_size")
    private String printSize;

    @Column(name = "print_colour")
    private String printColour;

    @Column(name = "print_side")
    private String printSide;

    @Column(name = "binding")
    private String binding;

    @Column(name = "binding_colour")
    private String bindingColour;

    @Column(name = "amount")
    private BigDecimal amount;

    @Column(name = "payment_status")
    private String paymentStatus;

    @Column(name = "printing_status")
    private String printingStatus;

    // Getters and Setters
}

package com.banking.microservice.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "loans")
public class Loan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    public Double amount;
    public String purpose;
    public String status;
    public User requestedBy;

	public Object getRequestyedBy;

    public User getRequestedBy() {
		return requestedBy;
	}
	public void setRequestedBy(User requestedBy) {
		this.requestedBy = requestedBy;
	}
	// getters
    public Long getId() { return id; }
    public Double getAmount() { return amount; }
    public String getPurpose() { return purpose; }
    public String getStatus() { return status; }

    // setters
    public void setId(Long id) { this.id = id; }
    public void setAmount(Double amount) { this.amount = amount; }
    public void setPurpose(String purpose) { this.purpose = purpose; }
    public void setStatus(String status) { this.status = status; }
}
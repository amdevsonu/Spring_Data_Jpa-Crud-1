package com.example.demo;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.TableGenerator;

@Entity
public class Product {
	@Id //use to map the variable with primary key column of the table
	//creating TABLE generator to set the value for primary key
	@TableGenerator(initialValue=100, name="pid", table="pid_seq_tbl")
	@GeneratedValue(strategy=GenerationType.TABLE, generator="pid")
	private Integer productId; //dont use @column annotation bcz if we dont use the variable name is used as table column name
	private String productName;
	private Double productPrice;
	
	public Integer getProductId() {
		return productId;
	}
	public void setProductId(Integer productId) {
		this.productId = productId;
	}
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	public Double getProductPrice() {
		return productPrice;
	}
	public void setProductPrice(Double productPrice) {
		this.productPrice = productPrice;
	}
}

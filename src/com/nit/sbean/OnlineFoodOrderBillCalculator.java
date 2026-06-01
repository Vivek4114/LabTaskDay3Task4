package com.nit.sbean;

import org.springframework.stereotype.Component;

@Component
public class OnlineFoodOrderBillCalculator {
	double foodCost;
	double deliveryCharge;
	double discountPercentage;

	public void setFoodCost(double foodCost) {
		this.foodCost = foodCost;
	}

	public void setDeliveryCharge(double deliveryCharge) {
		this.deliveryCharge = deliveryCharge;
	}

	public void setDiscountPercentage(double discountPercentage) {
		this.discountPercentage = discountPercentage;
	}

	public double generateBill() {
		double total = foodCost + deliveryCharge;
		double discount = total * discountPercentage / 100;
		double finalBill = total - discount;
		return finalBill;

	}

}

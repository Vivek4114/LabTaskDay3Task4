package com.nit.main;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.nit.sbean.OnlineFoodOrderBillCalculator;

public class DisplayOnlineFoodOrder {
	public static void main(String[] args) {
		ClassPathXmlApplicationContext ctx = new ClassPathXmlApplicationContext("com/nit/config/AppConfig.xml");
		OnlineFoodOrderBillCalculator ofbc = ctx.getBean(OnlineFoodOrderBillCalculator.class);
		ofbc.setDeliveryCharge(50);
		ofbc.setDiscountPercentage(10);
		ofbc.setFoodCost(450);	
		double bill = ofbc.generateBill();
		System.out.println("Total Bill is : " + bill);
	}

}

package com.kmii.payment;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

public class PayService {
	
	@Autowired
	private PayDao payDao;
	
	
	
	//트랜잭션 적용되는 메서드
	@Transactional
	public void ProcessPayment(int productid, int quantity) {
		
		int productPrice = 1000;
		
		// 둘중 하나가 오류나면 취소된다
		payDao.insertPayment(productid, quantity, quantity*productPrice);
		payDao.reduceStock(productid, quantity);

		
	}

}

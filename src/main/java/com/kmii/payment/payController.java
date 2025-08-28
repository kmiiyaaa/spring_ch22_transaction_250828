package com.kmii.payment;

import javax.servlet.ServletRequest;
import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class payController {

	
	@Autowired
	private PayService payService;
	
	
	@RequestMapping(value="/payForm")
	public String payForm() {
		return "pay";
	}
	
	@RequestMapping(value = "/payOk")
	public String payOk(HttpServletRequest request, Model model) {
		
		int productid = Integer.parseInt(request.getParameter("productid")); //제품 아이디
		int quantity = Integer.parseInt(request.getParameter("quantity")); //제품 구매 수량
		
// 트랜잭션 사용전 기존방법
//		PayDao payDao = new PayDao();
//		payDao.insertPayment(productid, quantity, quantity*1000);
//		payDao.reduceStock(productid, quantity); //재고 20->10
		
		payService.ProcessPayment(productid, quantity);
		
		return "pay";
	}
}

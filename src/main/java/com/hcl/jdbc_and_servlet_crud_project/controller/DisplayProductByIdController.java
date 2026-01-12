package com.hcl.jdbc_and_servlet_crud_project.controller;

import com.hcl.jdbc_and_servlet_crud_project.dao.ProductDao;
import com.hcl.jdbc_and_servlet_crud_project.dto.Product;

public class DisplayProductByIdController {

	public static void main(String[] args) {
		
		ProductDao dao = new ProductDao();
		
		Product product=dao.getProductByIdDao(675);
		
		//Optional class
		
		if(product!=null) {
			
			System.out.println(product);
		}else {
			System.out.println("check your code or given is not found");
		}
		
	}
}

package com.hcl.jdbc_and_servlet_crud_project.controller;

import com.hcl.jdbc_and_servlet_crud_project.dao.ProductDao;

public class DeleteProductByIdController {

	public static void main(String[] args) {
		
		ProductDao dao = new ProductDao();
		
		boolean b=dao.deleteProductByIdDao(675);
		
		String msg = b?"deleted":"given id not found or something wrong";
		
		System.out.println(msg);
	}
}

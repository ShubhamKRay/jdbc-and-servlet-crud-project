package com.hcl.jdbc_and_servlet_crud_project.controller;

import java.util.List;

import com.hcl.jdbc_and_servlet_crud_project.dao.ProductDao;
import com.hcl.jdbc_and_servlet_crud_project.dto.Product;

public class GetProductsByPriceUsingStoreProcedureController {

	public static void main(String[] args) {

		List<Product> products = new ProductDao().getMultipleProductByPriceDao(500);

		if (!products.isEmpty()) {

//			products.forEach(pro->System.out.println(pro));

			products.forEach(System.out::println);
		}
	}
}

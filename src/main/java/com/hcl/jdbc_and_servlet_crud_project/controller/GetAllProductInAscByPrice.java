package com.hcl.jdbc_and_servlet_crud_project.controller;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import com.hcl.jdbc_and_servlet_crud_project.dao.ProductDao;
import com.hcl.jdbc_and_servlet_crud_project.dto.Product;

public class GetAllProductInAscByPrice {

	public static void main(String[] args) {

		List<Product> products = new ProductDao().getAllProductDetailsDao();

		System.out.println("without sorted.........");

		for (Product product : products) {
			System.out.println(product);
		}

		List<Product> products2 = products.stream().sorted(Comparator.comparing(Product::getPrice).reversed())
				.collect(Collectors.toList());

		System.out.println(".................data sorted with price ASC.............");

		for (Product product : products2) {

			System.out.println(product);
		}
	}
}

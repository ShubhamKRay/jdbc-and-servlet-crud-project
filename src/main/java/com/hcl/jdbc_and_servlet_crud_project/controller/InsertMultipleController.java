package com.hcl.jdbc_and_servlet_crud_project.controller;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.hcl.jdbc_and_servlet_crud_project.dao.ProductDao;
import com.hcl.jdbc_and_servlet_crud_project.dto.Product;

public class InsertMultipleController {

	public static void main(String[] args) {

		ProductDao dao = new ProductDao();

		Product product1 = new Product();

		product1.setId(6655);
		product1.setName("cello-pen");
		product1.setColor("blue");
		product1.setPrice(4000);
		product1.setMfd(LocalDate.parse("2025-12-01"));
		product1.setExpd(LocalDate.parse("2025-12-31"));

		Product product2 = new Product();

		product2.setId(122);
		product2.setName("charger");
		product2.setColor("black");
		product2.setPrice(7060);
		product2.setMfd(LocalDate.parse("2025-12-01"));
		product2.setExpd(LocalDate.parse("2025-12-31"));

		Product product3 = new Product();

		product3.setId(44332);
		product3.setName("internet-connector");
		product3.setColor("white");
		product3.setPrice(78989);
		product3.setMfd(LocalDate.parse("2025-12-01"));
		product3.setExpd(LocalDate.parse("2025-12-31"));

		List<Product> products = new ArrayList<Product>(Arrays.asList(product1, product2, product3));

		dao.saveMultipleProductDao(products);
	}
}

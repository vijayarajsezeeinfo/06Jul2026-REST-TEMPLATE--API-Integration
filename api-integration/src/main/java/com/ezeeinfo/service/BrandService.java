package com.ezeeinfo.service;

import java.util.List;

import com.ezeeinfo.controller.io.BrandIO;

public interface BrandService {

	List<BrandIO> getAllBrands(String token, String namespaceCode);

	BrandIO getBrandByCode(String token, String code);

	BrandIO update(String token, BrandIO brandIO);
}

package com.ezeeinfo.client;

import java.util.List;

import com.ezeeinfo.controller.io.BrandIO;

public interface BrandClient {

	List<BrandIO> getAllBrands(String token, String namespaceCode);

	BrandIO getBrandByCode(String token, String code);

	BrandIO update(String token, BrandIO brandIO);
}

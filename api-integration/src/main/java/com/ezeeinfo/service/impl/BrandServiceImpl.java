package com.ezeeinfo.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ezeeinfo.client.BrandClient;
import com.ezeeinfo.controller.io.BrandIO;
import com.ezeeinfo.service.BrandService;

@Service
public class BrandServiceImpl implements BrandService {
	@Autowired
	BrandClient brandClient;

	@Override
	public List<BrandIO> getAllBrands(String token, String namespaceCode) {
		return brandClient.getAllBrands(token, namespaceCode);
	}

	@Override
	public BrandIO getBrandByCode(String token, String code) {
		return brandClient.getBrandByCode(token, code);
	}

	@Override
	public BrandIO update(String token, BrandIO brandIO) {
		return brandClient.update(token, brandIO);
	}

}
